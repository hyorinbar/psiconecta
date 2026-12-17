package br.com.ifba.psiconecta.registrohumor.service;

import br.com.ifba.psiconecta.registrohumor.dao.RegistroHumorIDao;
import br.com.ifba.psiconecta.registrohumor.entity.Humor;
import br.com.ifba.psiconecta.registrohumor.entity.RegistroHumor;
import br.com.ifba.psiconecta.usuario.entity.Paciente;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegistroHumorService implements RegistroHumorIService {

    private final RegistroHumorIDao registroHumorDao;

    public RegistroHumorService(RegistroHumorIDao registroHumorDao) {
        this.registroHumorDao = registroHumorDao;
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
}