package br.com.ifba.psiconecta.usuario.dao;

import br.com.ifba.psiconecta.usuario.dao.UsuarioIDao;
import br.com.ifba.psiconecta.usuario.entity.Genero;
import br.com.ifba.psiconecta.usuario.entity.Usuario;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
class UsuarioIDaoTest {

    @Autowired
    private UsuarioIDao dao;

    private Usuario novoUsuario() {
        Usuario u = new Usuario();
        u.setNome("Maria Teste");
        u.setCpf("12345678909");
        u.setDataNascimento(LocalDate.of(1995, 5, 20));
        u.setGenero(Genero.FEMININO);
        u.setEmail("maria@teste.com");
        u.setLogin("maria.teste");
        u.setSenha("senha123");
        return u;
    }

    @Test
    void salvaEBuscaPorLogin() {
        Usuario salvo = dao.save(novoUsuario());
        assertNotNull(salvo.getId());

        Usuario achado = dao.findByLogin("maria.teste");
        assertNotNull(achado);
        assertEquals("Maria Teste", achado.getNome());
        assertNull(dao.findByLogin("nao.existe"));
    }

    @Test
    void existsDetectaDuplicados() {
        dao.save(novoUsuario());

        assertTrue(dao.existsByLogin("maria.teste"));
        assertTrue(dao.existsByEmail("maria@teste.com"));
        assertTrue(dao.existsByCpf("12345678909"));
        assertFalse(dao.existsByLogin("outro.login"));
    }
}