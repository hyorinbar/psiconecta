package br.com.ifba.psiconecta.usuario.controller;

import br.com.ifba.psiconecta.usuario.entity.Usuario;

public interface ContaIController {

    void excluirConta(Usuario usuario, String senha);
}
