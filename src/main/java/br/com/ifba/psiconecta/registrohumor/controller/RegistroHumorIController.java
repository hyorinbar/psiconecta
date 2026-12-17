package br.com.ifba.psiconecta.registrohumor.controller;

import br.com.ifba.psiconecta.registrohumor.entity.Humor;
import br.com.ifba.psiconecta.registrohumor.entity.RegistroHumor;
import br.com.ifba.psiconecta.usuario.entity.Paciente;

import java.util.List;

public interface RegistroHumorIController {

    RegistroHumor registrar(
            Paciente paciente,
            Humor humor,
            String descricao
    );

    List<RegistroHumor> listarPorPaciente(Paciente paciente);
}