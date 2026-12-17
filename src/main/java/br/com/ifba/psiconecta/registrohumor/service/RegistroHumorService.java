package br.com.ifba.psiconecta.registrohumor.service;

import br.com.ifba.psiconecta.registrohumor.entity.Humor;
import br.com.ifba.psiconecta.registrohumor.entity.RegistroHumor;
import br.com.ifba.psiconecta.usuario.entity.Paciente;

import java.util.List;

public interface RegistroHumorIService {

    RegistroHumor registrar(
            Paciente paciente,
            Humor humor,
            String descricao
    );

    List<RegistroHumor> listarPorPaciente(Paciente paciente);
}
