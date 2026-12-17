package br.com.ifba.psiconecta.usuario.controller;

import br.com.ifba.psiconecta.usuario.entity.Usuario;

public interface UsuarioIController {

    Usuario autenticar(String login, String senha);

    Usuario atualizar(Usuario dados);

    void alterarSenha(Long id, String senhaAtual, String novaSenha);
}