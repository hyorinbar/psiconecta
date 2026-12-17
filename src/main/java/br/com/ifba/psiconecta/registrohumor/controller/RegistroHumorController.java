package br.com.ifba.psiconecta.registrohumor.controller;

import br.com.ifba.psiconecta.registrohumor.entity.Humor;
import br.com.ifba.psiconecta.registrohumor.entity.RegistroHumor;
import br.com.ifba.psiconecta.registrohumor.service.RegistroHumorIService;
import br.com.ifba.psiconecta.usuario.entity.Paciente;
import br.com.ifba.psiconecta.usuario.entity.Psicologo;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class RegistroHumorController implements RegistroHumorIController {

    private final RegistroHumorIService registroHumorService;

    @Override
    public RegistroHumor registrar(Paciente paciente, Humor humor, String descricao) {
        return registroHumorService.registrar(paciente, humor, descricao);
    }

    @Override
    public RegistroHumor atualizar(Long registroId, Paciente paciente, Humor humor, String descricao) {
        return registroHumorService.atualizar(registroId, paciente, humor, descricao);
    }

    @Override
    public void excluir(Long registroId, Paciente paciente) {
        registroHumorService.excluir(registroId, paciente);
    }

    @Override
    public List<RegistroHumor> listarPorPaciente(Paciente paciente) {
        return registroHumorService.listarPorPaciente(paciente);
    }

    @Override
    public List<RegistroHumor> listarPorPacienteVinculado(Paciente paciente, Psicologo psicologo) {
        return registroHumorService.listarPorPacienteVinculado(paciente, psicologo);
    }
}
