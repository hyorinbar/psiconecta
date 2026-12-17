
package br.com.ifba.psiconecta.registrohumor.controller;

import br.com.ifba.psiconecta.registrohumor.entity.Humor;
import br.com.ifba.psiconecta.registrohumor.entity.RegistroHumor;
import br.com.ifba.psiconecta.registrohumor.service.RegistroHumorIService;
import br.com.ifba.psiconecta.usuario.entity.Paciente;
import br.com.ifba.psiconecta.usuario.entity.Psicologo;

import java.util.List;

import org.springframework.stereotype.Controller;

@Controller
public class RegistroHumorController implements RegistroHumorIController {

    private final RegistroHumorIService registroHumorService;

    public RegistroHumorController(
            RegistroHumorIService registroHumorService) {
        this.registroHumorService = registroHumorService;
    }

    @Override
    public RegistroHumor registrar(
            Paciente paciente,
            Humor humor,
            String descricao) {

        return registroHumorService.registrar(
                paciente,
                humor,
                descricao
        );
    }

    @Override
    public List<RegistroHumor> listarPorPaciente(Paciente paciente) {
        return registroHumorService.listarPorPaciente(paciente);
    }

    @Override
    public List<RegistroHumor> listarPorPacienteVinculado(
            Paciente paciente,
            Psicologo psicologo) {

        return registroHumorService.listarPorPacienteVinculado(
                paciente,
                psicologo
        );
    }
}

