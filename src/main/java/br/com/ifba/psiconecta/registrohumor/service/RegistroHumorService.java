
package br.com.ifba.psiconecta.registrohumor.service;

import br.com.ifba.psiconecta.registrohumor.dao.RegistroHumorIDao;
import br.com.ifba.psiconecta.registrohumor.entity.Humor;
import br.com.ifba.psiconecta.registrohumor.entity.RegistroHumor;
import br.com.ifba.psiconecta.usuario.entity.Paciente;
import br.com.ifba.psiconecta.usuario.entity.Psicologo;
import br.com.ifba.psiconecta.vinculo.dao.VinculoIDao;
import br.com.ifba.psiconecta.vinculo.entity.StatusVinculo;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegistroHumorService implements RegistroHumorIService {

    private final RegistroHumorIDao registroHumorDao;
    private final VinculoIDao vinculoDao;

    public RegistroHumorService(
            RegistroHumorIDao registroHumorDao,
            VinculoIDao vinculoDao) {

        this.registroHumorDao = registroHumorDao;
        this.vinculoDao = vinculoDao;
    }

    @Override
    @Transactional
    public RegistroHumor registrar(
            Paciente paciente,
            Humor humor,
            String descricao) {

        if (paciente == null) {
            throw new IllegalArgumentException(
                    "É necessário informar o paciente."
            );
        }

        if (humor == null) {
            throw new IllegalArgumentException(
                    "Selecione como você está se sentindo."
            );
        }

        RegistroHumor registro = new RegistroHumor();

        registro.setPaciente(paciente);
        registro.setHumor(humor);
        registro.setDescricao(
                descricao == null ? "" : descricao.trim()
        );
        registro.setDataRegistro(LocalDateTime.now());

        return registroHumorDao.save(registro);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RegistroHumor> listarPorPaciente(Paciente paciente) {

        if (paciente == null) {
            throw new IllegalArgumentException(
                    "É necessário informar o paciente."
            );
        }

        return registroHumorDao
                .findByPacienteOrderByDataRegistroDesc(paciente);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RegistroHumor> listarPorPacienteVinculado(
            Paciente paciente,
            Psicologo psicologo) {

        if (paciente == null || psicologo == null) {
            throw new IllegalArgumentException(
                    "É necessário informar o paciente e o psicólogo."
            );
        }

        boolean possuiVinculoAtivo =
                vinculoDao.existsByPacienteAndPsicologoAndStatus(
                        paciente,
                        psicologo,
                        StatusVinculo.ATIVO
                );

        if (!possuiVinculoAtivo) {
            throw new IllegalArgumentException(
                    "Você não possui um vínculo ativo com este paciente."
            );
        }

        return registroHumorDao
                .findByPacienteOrderByDataRegistroDesc(paciente);
    }
}
