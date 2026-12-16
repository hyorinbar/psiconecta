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
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VinculoService implements VinculoIService {

    private final VinculoIDao dao;
    private final PsicologoIDao psicologoDao;

    @Override
    public List<Psicologo> buscarPsicologos(String nome) {
        String filtro = (nome == null) ? "" : nome.trim().toLowerCase();
        return psicologoDao.findAll().stream()
                .filter(p -> p.getUsuario().getNome().toLowerCase().contains(filtro))
                .sorted(Comparator.comparing((Psicologo p) -> p.getUsuario().getNome().toLowerCase()))
                .toList();
    }

    @Override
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
        return dao.save(vinculo);
    }

    @Override
    public Vinculo aceitar(Long vinculoId, Psicologo psicologo) {
        Vinculo vinculo = carregarDoPsicologo(vinculoId, psicologo);
        exigirStatus(vinculo, StatusVinculo.PENDENTE, "Esta solicitação não está mais pendente.");
        if (dao.existsByPacienteAndStatus(vinculo.getPaciente(), StatusVinculo.ATIVO)) {
            throw new NegocioException("Este paciente já possui um vínculo ativo.");
        }
        vinculo.setStatus(StatusVinculo.ATIVO);
        vinculo.setDataResposta(LocalDateTime.now());
        return dao.save(vinculo);
    }

    @Override
    public Vinculo recusar(Long vinculoId, Psicologo psicologo) {
        Vinculo vinculo = carregarDoPsicologo(vinculoId, psicologo);
        exigirStatus(vinculo, StatusVinculo.PENDENTE, "Esta solicitação não está mais pendente.");
        vinculo.setStatus(StatusVinculo.RECUSADO);
        vinculo.setDataResposta(LocalDateTime.now());
        return dao.save(vinculo);
    }

    @Override
    public Vinculo encerrar(Long vinculoId, Psicologo psicologo) {
        Vinculo vinculo = carregarDoPsicologo(vinculoId, psicologo);
        exigirStatus(vinculo, StatusVinculo.ATIVO, "Só é possível encerrar um vínculo ativo.");
        vinculo.setStatus(StatusVinculo.ENCERRADO);
        return dao.save(vinculo);
    }

    @Override
    public List<Vinculo> listarDoPaciente(Paciente paciente) {
        return dao.findByPacienteOrderByDataSolicitacaoDesc(paciente);
    }

    @Override
    public List<Vinculo> listarDoPsicologo(Psicologo psicologo) {
        return dao.findByPsicologoOrderByDataSolicitacaoDesc(psicologo);
    }

    @Override
    public boolean existeVinculoAtivo(Paciente paciente, Psicologo psicologo) {
        return dao.existsByPacienteAndPsicologoAndStatus(paciente, psicologo, StatusVinculo.ATIVO);
    }

    /** Carrega o vínculo e garante que ele pertence a este psicólogo (controle de acesso). */
    private Vinculo carregarDoPsicologo(Long vinculoId, Psicologo psicologo) {
        Vinculo vinculo = dao.findById(vinculoId)
                .orElseThrow(() -> new NegocioException("Vínculo não encontrado."));
        if (psicologo == null || !vinculo.getPsicologo().getId().equals(psicologo.getId())) {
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