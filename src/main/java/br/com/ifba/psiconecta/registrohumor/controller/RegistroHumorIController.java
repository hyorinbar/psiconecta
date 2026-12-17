package br.com.ifba.psiconecta.registrohumor.controller;

import br.com.ifba.psiconecta.registrohumor.entity.Humor;
import br.com.ifba.psiconecta.registrohumor.entity.RegistroHumor;
import br.com.ifba.psiconecta.usuario.entity.Paciente;
import br.com.ifba.psiconecta.usuario.entity.Psicologo;
import java.util.List;

public interface RegistroHumorIController {

    RegistroHumor registrar(Paciente paciente, Humor humor, String descricao);

    RegistroHumor atualizar(Long registroId, Paciente paciente, Humor humor, String descricao);

    void excluir(Long registroId, Paciente paciente);

    List<RegistroHumor> listarPorPaciente(Paciente paciente);

    List<RegistroHumor> listarPorPacienteVinculado(Paciente paciente, Psicologo psicologo);
}
