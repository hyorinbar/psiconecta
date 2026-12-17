package br.com.ifba.psiconecta.usuario.dao;

import br.com.ifba.psiconecta.usuario.entity.Usuario;
import java.util.Optional;

public interface UsuarioIDao {

    Usuario save(Usuario usuario);

    Usuario findByLogin(String login);

    Usuario findByEmail(String email);

    Optional<Usuario> findById(Long id);

    void delete(Usuario usuario);

    boolean existsByLogin(String login);

    boolean existsByEmail(String email);

    boolean existsByCpf(String cpf);
}