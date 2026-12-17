package br.com.ifba.psiconecta.usuario.dao;

import br.com.ifba.psiconecta.usuario.entity.Psicologo;
import br.com.ifba.psiconecta.usuario.entity.Usuario;
import java.util.List;

public interface PsicologoIDao {

    Psicologo save(Psicologo psicologo);

    void delete(Psicologo psicologo);

    Psicologo findByUsuario(Usuario usuario);

    boolean existsByCrp(String crp);
    
    List<Psicologo> findByUsuarioNomeContainingIgnoreCaseOrderByUsuarioNomeAsc(String nome);
}
