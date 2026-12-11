package br.com.ifba.psiconecta.usuario.controller;

import br.com.ifba.psiconecta.usuario.entity.Paciente;
import br.com.ifba.psiconecta.usuario.entity.Psicologo;
import br.com.ifba.psiconecta.usuario.entity.Usuario;
import br.com.ifba.psiconecta.usuario.service.PerfilIService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class PerfilController implements PerfilIController {

    private final PerfilIService service;

    @Override
    public Paciente cadastrarPaciente(Usuario novoUsuario) {
        return service.cadastrarPaciente(novoUsuario);
    }

    @Override
    public Psicologo cadastrarPsicologo(Usuario novoUsuario, String crp) {
        return service.cadastrarPsicologo(novoUsuario, crp);
    }

    @Override
    public Paciente adicionarPerfilPaciente(Usuario usuario) {
        return service.adicionarPerfilPaciente(usuario);
    }

    @Override
    public Psicologo adicionarPerfilPsicologo(Usuario usuario, String crp) {
        return service.adicionarPerfilPsicologo(usuario, crp);
    }

    @Override
    public Paciente buscarPaciente(Usuario usuario) {
        return service.buscarPaciente(usuario);
    }

    @Override
    public Psicologo buscarPsicologo(Usuario usuario) {
        return service.buscarPsicologo(usuario);
    }
}