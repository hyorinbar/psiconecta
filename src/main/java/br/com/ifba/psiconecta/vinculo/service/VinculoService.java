package br.com.ifba.psiconecta.vinculo.service;

import br.com.ifba.psiconecta.infrastructure.exception.NegocioException;
import br.com.ifba.psiconecta.usuario.dao.PsicologoIDao;
import br.com.ifba.psiconecta.usuario.entity.Paciente;
import br.com.ifba.psiconecta.usuario.entity.Psicologo;
import br.com.ifba.psiconecta.vinculo.dao.VinculoIDao;
import br.com.ifba.psiconecta.vinculo.entity.StatusVinculo;
import br.com.ifba.psiconecta.vinculo.entity.Vinculo;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class VinculoService implements VinculoIService {

    private final VinculoIDao dao;
    private final PsicologoIDao psicologoDao;

    @Override
    @Transactional(readOnly = true)
    public List<Psicologo> buscarPsicologos(String nome) {
        String termo = (nome == null) ? "" : nome.trim();
        if (termo.length() < 2) {
            throw new NegocioException("Digite pelo menos 2 letras do nome do psicólogo para pesquisar.");
        }
        return psicologoDao.findByUsuarioNomeContainingIgnoreCaseOrderByUsuarioNomeAsc(termo);
    }

    @Override
    @Transactional
    public Vinculo solicitar(Paciente paciente, Psicologo psicologo) {
        if (paciente == null || psicologo == null) {
            throw new NegocioException("Selecione um psicólogo.");
        }
        if (paciente.getUsuario().getId().equals(psicologo.getUsuario().getId())) {
            throw new NegocioException("Você não pode se vincular a você mesmo.");
        }
        if (dao.existsByPacienteAndPsicologoAndStatus(paciente, psicologo, StatusVinculo.PENDENTE)
                || dao.existsByPacienteAndPsicologoAndStatus(paciente, psicologo, StatusVinculo.ATIVO)) {
            throw new NegocioException("Já existe uma solicitação pendente ou um vínculo ativo com este psicólogo.");
        }
        if (dao.existsByPacienteAndStatus(paciente, StatusVinculo.ATIVO)) {
            throw new NegocioException("Você já possui um vínculo ativo. Ele precisa ser encerrado antes de solicitar outro.");
        }

        Vinculo vinculo = new Vinculo();
        vinculo.setPaciente(paciente);
        vinculo.setPsicologo(psicologo);
        vinculo.setStatus(StatusVinculo.PENDENTE);
        vinculo.setDataSolicitacao(LocalDateTime.now());
        Vinculo salvo = dao.save(vinculo);
        log.info("Vínculo {} solicitado (paciente {}, psicólogo {})", salvo.getId(), paciente.getId(), psicologo.getId());
        return salvo;
    }

    @Override
    @Transactional
    public Vinculo aceitar(Long vinculoId, Psicologo psicologo) {
        Vinculo vinculo = carregarDoPsicologo(vinculoId, psicologo);
        exigirStatus(vinculo, StatusVinculo.PENDENTE, "Esta solicitação não está mais pendente.");
        if (dao.existsByPacienteAndStatus(vinculo.getPaciente(), StatusVinculo.ATIVO)) {
            throw new NegocioException("Este paciente já possui um vínculo ativo.");
        }
        vinculo.setStatus(StatusVinculo.ATIVO);
        vinculo.setDataResposta(LocalDateTime.now());
        log.info("Vínculo {} aceito", vinculoId);
        return dao.save(vinculo);
    }

    @Override
    @Transactional
    public Vinculo recusar(Long vinculoId, Psicologo psicologo) {
        Vinculo vinculo = carregarDoPsicologo(vinculoId, psicologo);
        exigirStatus(vinculo, StatusVinculo.PENDENTE, "Esta solicitação não está mais pendente.");
        vinculo.setStatus(StatusVinculo.RECUSADO);
        vinculo.setDataResposta(LocalDateTime.now());
        log.info("Vínculo {} recusado", vinculoId);
        return dao.save(vinculo);
    }

    @Override
    @Transactional
    public Vinculo encerrar(Long vinculoId, Psicologo psicologo) {
        Vinculo vinculo = carregarDoPsicologo(vinculoId, psicologo);
        exigirStatus(vinculo, StatusVinculo.ATIVO, "Só é possível encerrar um vínculo ativo.");
        vinculo.setStatus(StatusVinculo.ENCERRADO);
        log.info("Vínculo {} encerrado", vinculoId);
        return dao.save(vinculo);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vinculo> listarDoPaciente(Paciente paciente) {
        return dao.findByPacienteOrderByDataSolicitacaoDesc(paciente);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Vinculo> listarDoPsicologo(Psicologo psicologo) {
        return dao.findByPsicologoOrderByDataSolicitacaoDesc(psicologo);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existeVinculoAtivo(Paciente paciente, Psicologo psicologo) {
        return dao.existsByPacienteAndPsicologoAndStatus(paciente, psicologo, StatusVinculo.ATIVO);
    }

    /** Carrega o vínculo e garante que ele pertence a este psicólogo (controle de acesso). */
    private Vinculo carregarDoPsicologo(Long vinculoId, Psicologo psicologo) {
        Vinculo vinculo = dao.findById(vinculoId)
                .orElseThrow(() -> new NegocioException("Vínculo não encontrado."));
        if (psicologo == null || !vinculo.getPsicologo().getId().equals(psicologo.getId())) {
            log.warn("Acesso negado ao vínculo {}", vinculoId);
            throw new NegocioException("Você não tem permissão para gerenciar este vínculo.");
        }
        return vinculo;
    }

    private void exigirStatus(Vinculo vinculo, StatusVinculo esperado, String mensagem) {
        if (vinculo.getStatus() != esperado) {
            throw new NegocioException(mensagem);
        }
    }
}