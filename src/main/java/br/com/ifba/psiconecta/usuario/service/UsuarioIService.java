package br.com.ifba.psiconecta.usuario.service;

import br.com.ifba.psiconecta.usuario.entity.Usuario;

public interface UsuarioIService {

    Usuario cadastrar(Usuario usuario);

    Usuario autenticar(String login, String senha);
}