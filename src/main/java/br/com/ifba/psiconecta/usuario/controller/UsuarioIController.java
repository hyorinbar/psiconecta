package br.com.ifba.psiconecta.usuario.controller;

import br.com.ifba.psiconecta.usuario.entity.Usuario;

public interface UsuarioIController {

    Usuario autenticar(String login, String senha);
}