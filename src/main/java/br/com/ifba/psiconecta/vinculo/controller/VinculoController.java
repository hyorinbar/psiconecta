package br.com.ifba.psiconecta.vinculo.controller;

import br.com.ifba.psiconecta.usuario.entity.Paciente;
import br.com.ifba.psiconecta.usuario.entity.Psicologo;
import br.com.ifba.psiconecta.vinculo.entity.Vinculo;
import br.com.ifba.psiconecta.vinculo.service.VinculoIService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class VinculoController implements VinculoIController {

    private final VinculoIService service;

    @Override
    public List<Psicologo> buscarPsicologos(String nome) {
        return service.buscarPsicologos(nome);
    }

    @Override
    public Vinculo solicitar(Paciente paciente, Psicologo psicologo) {
        return service.solicitar(paciente, psicologo);
    }

    @Override
    public Vinculo aceitar(Long vinculoId, Psicologo psicologo) {
        return service.aceitar(vinculoId, psicologo);
    }

    @Override
    public Vinculo recusar(Long vinculoId, Psicologo psicologo) {
        return service.recusar(vinculoId, psicologo);
    }

    @Override
    public Vinculo encerrar(Long vinculoId, Psicologo psicologo) {
        return service.encerrar(vinculoId, psicologo);
    }

    @Override
    public List<Vinculo> listarDoPaciente(Paciente paciente) {
        return service.listarDoPaciente(paciente);
    }

    @Override
    public List<Vinculo> listarDoPsicologo(Psicologo psicologo) {
        return service.listarDoPsicologo(psicologo);
    }
}
