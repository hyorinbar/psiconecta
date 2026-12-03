package br.com.ifba.psiconecta.usuario.dao;

import br.com.ifba.psiconecta.usuario.entity.Usuario;

public interface UsuarioIDao {

    Usuario save(Usuario usuario);

    Usuario findByLogin(String login);

    boolean existsByLogin(String login);

    boolean existsByEmail(String email);

    boolean existsByCpf(String cpf);
}