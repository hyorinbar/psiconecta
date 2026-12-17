package br.com.ifba.psiconecta.usuario.service;

import br.com.ifba.psiconecta.usuario.entity.Usuario;

public interface UsuarioIService {

    Usuario cadastrar(Usuario usuario);

    Usuario autenticar(String login, String senha);

    Usuario buscarPorId(Long id);

    /** Atualiza nome, data de nascimento, gênero, e-mail e login. CPF e senha não mudam aqui. */
    Usuario atualizar(Usuario dados);

    void alterarSenha(Long id, String senhaAtual, String novaSenha);
}