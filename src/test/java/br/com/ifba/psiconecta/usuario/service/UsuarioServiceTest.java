package br.com.ifba.psiconecta.usuario.service;

import br.com.ifba.psiconecta.infrastructure.exception.NegocioException;
import br.com.ifba.psiconecta.usuario.dao.UsuarioIDao;
import br.com.ifba.psiconecta.usuario.entity.Genero;
import br.com.ifba.psiconecta.usuario.entity.Usuario;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class UsuarioServiceTest {

    // DAO falso: só 5 métodos, guarda em memória, sem banco e sem Spring
    private static class FakeUsuarioDao implements UsuarioIDao {
        private final List<Usuario> banco = new ArrayList<>();
        private long proximoId = 1;

        @Override
        public Usuario save(Usuario u) {
            u.setId(proximoId++);
            banco.add(u);
            return u;
        }

        @Override
        public Usuario findByLogin(String login) {
            return banco.stream().filter(u -> u.getLogin().equals(login)).findFirst().orElse(null);
        }

        @Override
        public boolean existsByLogin(String login) {
            return banco.stream().anyMatch(u -> u.getLogin().equals(login));
        }

        @Override
        public boolean existsByEmail(String email) {
            return banco.stream().anyMatch(u -> u.getEmail().equals(email));
        }

        @Override
        public boolean existsByCpf(String cpf) {
            return banco.stream().anyMatch(u -> u.getCpf().equals(cpf));
        }
    }

    private UsuarioService service;

    @BeforeEach
    void preparar() {
        service = new UsuarioService(new FakeUsuarioDao());
    }

    private Usuario usuarioValido() {
        Usuario u = new Usuario();
        u.setNome("Maria Teste");
        u.setCpf("123.456.789-09");
        u.setDataNascimento(LocalDate.of(1995, 5, 20));
        u.setGenero(Genero.FEMININO);
        u.setEmail("maria@teste.com");
        u.setLogin("maria.teste");
        u.setSenha("senha1234");
        return u;
    }

    @Test
    void cadastraEGuardaCpfSoComDigitos() {
        Usuario salvo = service.cadastrar(usuarioValido());

        assertNotNull(salvo.getId());
        assertEquals("12345678909", salvo.getCpf());
    }

    @Test
    void recusaCpfInvalido() {
        Usuario u = usuarioValido();
        u.setCpf("111.111.111-11");
        NegocioException e = assertThrows(NegocioException.class, () -> service.cadastrar(u));
        assertEquals("CPF inválido.", e.getMessage());
    }

    @Test
    void recusaSenhaCurta() {
        Usuario u = usuarioValido();
        u.setSenha("123");
        assertThrows(NegocioException.class, () -> service.cadastrar(u));
    }

    @Test
    void recusaDataDeNascimentoFutura() {
        Usuario u = usuarioValido();
        u.setDataNascimento(LocalDate.now().plusDays(1));
        assertThrows(NegocioException.class, () -> service.cadastrar(u));
    }

    @Test
    void recusaLoginDuplicado() {
        service.cadastrar(usuarioValido());

        Usuario outro = usuarioValido();
        outro.setCpf("529.982.247-25");
        outro.setEmail("outro@teste.com");
        NegocioException e = assertThrows(NegocioException.class, () -> service.cadastrar(outro));
        assertEquals("Este login já está em uso.", e.getMessage());
    }

    @Test
    void autenticaComLoginESenhaCorretos() {
        Usuario salvo = service.cadastrar(usuarioValido());
        Usuario logado = service.autenticar("maria.teste", "senha1234");
        assertSame(salvo, logado);
    }

    @Test
    void recusaSenhaErradaEUsuarioInexistenteComAMesmaMensagem() {
        service.cadastrar(usuarioValido());

        NegocioException senhaErrada = assertThrows(NegocioException.class,
                () -> service.autenticar("maria.teste", "errada123"));
        NegocioException semUsuario = assertThrows(NegocioException.class,
                () -> service.autenticar("ninguem", "senha1234"));

        assertEquals(senhaErrada.getMessage(), semUsuario.getMessage());
    }
}