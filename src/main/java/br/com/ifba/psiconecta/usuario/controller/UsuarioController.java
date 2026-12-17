package br.com.ifba.psiconecta.usuario.controller;

import br.com.ifba.psiconecta.usuario.entity.Usuario;
import br.com.ifba.psiconecta.usuario.service.UsuarioIService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class UsuarioController implements UsuarioIController {

    private final UsuarioIService service;

    @Override
    public Usuario autenticar(String login, String senha) {
        return service.autenticar(login, senha);
    }

    @Override
    public Usuario atualizar(Usuario dados) {
        return service.atualizar(dados);
    }

    @Override
    public void alterarSenha(Long id, String senhaAtual, String novaSenha) {
        service.alterarSenha(id, senhaAtual, novaSenha);
    }
}