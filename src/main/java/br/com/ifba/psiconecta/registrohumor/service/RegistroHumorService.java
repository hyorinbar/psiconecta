package br.com.ifba.psiconecta.registrohumor.service;

import br.com.ifba.psiconecta.infrastructure.exception.NegocioException;
import br.com.ifba.psiconecta.registrohumor.dao.RegistroHumorIDao;
import br.com.ifba.psiconecta.registrohumor.entity.Humor;
import br.com.ifba.psiconecta.registrohumor.entity.RegistroHumor;
import br.com.ifba.psiconecta.usuario.entity.Paciente;
import br.com.ifba.psiconecta.usuario.entity.Psicologo;
import br.com.ifba.psiconecta.vinculo.dao.VinculoIDao;
import br.com.ifba.psiconecta.vinculo.entity.StatusVinculo;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class RegistroHumorService implements RegistroHumorIService {

    private final RegistroHumorIDao registroHumorDao;
    private final VinculoIDao vinculoDao;

    @Override
    @Transactional
    public RegistroHumor registrar(Paciente paciente, Humor humor, String descricao) {
        exigirPaciente(paciente);
        exigirHumor(humor);

        RegistroHumor registro = new RegistroHumor();
        registro.setPaciente(paciente);
        registro.setHumor(humor);
        registro.setDescricao(limpar(descricao));
        registro.setDataRegistro(LocalDateTime.now());

        RegistroHumor salvo = registroHumorDao.save(registro);
        log.info("Registro de humor {} criado para o paciente {}", salvo.getId(), paciente.getId());
        return salvo;
    }

    @Override
    @Transactional
    public RegistroHumor atualizar(Long registroId, Paciente paciente, Humor humor, String descricao) {
        exigirHumor(humor);
        RegistroHumor registro = carregarDoPaciente(registroId, paciente);

        registro.setHumor(humor);
        registro.setDescricao(limpar(descricao));

        RegistroHumor salvo = registroHumorDao.save(registro);
        log.info("Registro de humor {} atualizado", registroId);
        return salvo;
    }

    @Override
    @Transactional
    public void excluir(Long registroId, Paciente paciente) {
        RegistroHumor registro = carregarDoPaciente(registroId, paciente);
        registroHumorDao.deleteById(registro.getId());
        log.info("Registro de humor {} excluído", registroId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RegistroHumor> listarPorPaciente(Paciente paciente) {
        exigirPaciente(paciente);
        return registroHumorDao.findByPacienteOrderByDataRegistroDesc(paciente);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RegistroHumor> listarPorPacienteVinculado(Paciente paciente, Psicologo psicologo) {
        if (paciente == null || psicologo == null) {
            throw new NegocioException("É necessário informar o paciente e o psicólogo.");
        }

        boolean possuiVinculoAtivo = vinculoDao.existsByPacienteAndPsicologoAndStatus(
                paciente, psicologo, StatusVinculo.ATIVO);

        if (!possuiVinculoAtivo) {
            log.warn("Psicólogo {} tentou ver registros do paciente {} sem vínculo ativo",
                    psicologo.getId(), paciente.getId());
            throw new NegocioException("Você não possui um vínculo ativo com este paciente.");
        }

        return registroHumorDao.findByPacienteOrderByDataRegistroDesc(paciente);
    }

    /** Carrega o registro e garante que ele pertence a este paciente (controle de acesso). */
    private RegistroHumor carregarDoPaciente(Long registroId, Paciente paciente) {
        exigirPaciente(paciente);
        RegistroHumor registro = registroHumorDao.findById(registroId)
                .orElseThrow(() -> new NegocioException("Registro não encontrado."));
        if (!registro.getPaciente().getId().equals(paciente.getId())) {
            log.warn("Paciente {} tentou alterar o registro {} de outro paciente", paciente.getId(), registroId);
            throw new NegocioException("Você não tem permissão para alterar este registro.");
        }
        return registro;
    }

    private void exigirPaciente(Paciente paciente) {
        if (paciente == null) {
            throw new NegocioException("É necessário informar o paciente.");
        }
    }

    private void exigirHumor(Humor humor) {
        if (humor == null) {
            throw new NegocioException("Selecione como você está se sentindo.");
        }
    }

    private String limpar(String texto) {
        return texto == null ? "" : texto.trim();
    }
}
