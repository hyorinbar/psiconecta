package br.com.ifba.psiconecta.usuario.service;

import br.com.ifba.psiconecta.usuario.entity.Usuario;

public interface ContaIService {

    /** Exclui a conta e tudo que depende dela (perfis, vínculos e registros), após confirmar a senha. */
    void excluirConta(Usuario usuario, String senha);
}
