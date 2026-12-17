package br.com.ifba.psiconecta.usuario.service;

import br.com.ifba.psiconecta.infrastructure.exception.NegocioException;
import br.com.ifba.psiconecta.usuario.dao.UsuarioIDao;
import br.com.ifba.psiconecta.usuario.entity.Genero;
import br.com.ifba.psiconecta.usuario.entity.Usuario;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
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
            if (u.getId() == null) {
                u.setId(proximoId++);
                banco.add(u);
            }
            return u;
        }

        @Override
        public Usuario findByEmail(String email) {
            return banco.stream().filter(u -> u.getEmail().equals(email)).findFirst().orElse(null);
        }

        @Override
        public Optional<Usuario> findById(Long id) {
            return banco.stream().filter(u -> u.getId().equals(id)).findFirst();
        }

        @Override
        public void delete(Usuario usuario) {
            banco.remove(usuario);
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
    void guardaASenhaCriptografadaComBCrypt() {
        Usuario salvo = service.cadastrar(usuarioValido());

        assertNotEquals("senha1234", salvo.getSenha());
        assertTrue(salvo.getSenha().startsWith("$2"));
    }

    private Usuario segundoUsuario() {
        Usuario u = usuarioValido();
        u.setCpf("529.982.247-25");
        u.setEmail("joao@teste.com");
        u.setLogin("joao.teste");
        return u;
    }

    @Test
    void atualizaDadosSemMexerNoCpfNemNaSenha() {
        Usuario salvo = service.cadastrar(usuarioValido());
        String senhaHash = salvo.getSenha();

        Usuario dados = new Usuario();
        dados.setId(salvo.getId());
        dados.setNome("  Maria Nova  ");
        dados.setDataNascimento(LocalDate.of(1990, 1, 10));
        dados.setGenero(Genero.OUTRO);
        dados.setEmail("nova@teste.com");
        dados.setLogin("maria.nova");
        dados.setCpf("00000000000"); // deve ser ignorado
        dados.setSenha("outra-senha"); // deve ser ignorada

        Usuario atualizado = service.atualizar(dados);

        assertEquals("Maria Nova", atualizado.getNome());
        assertEquals("nova@teste.com", atualizado.getEmail());
        assertEquals("maria.nova", atualizado.getLogin());
        assertEquals(Genero.OUTRO, atualizado.getGenero());
        assertEquals("12345678909", atualizado.getCpf());
        assertEquals(senhaHash, atualizado.getSenha());
    }

    @Test
    void atualizarPermiteManterOMesmoLoginEEmail() {
        Usuario salvo = service.cadastrar(usuarioValido());

        Usuario dados = new Usuario();
        dados.setId(salvo.getId());
        dados.setNome("Maria Teste");
        dados.setDataNascimento(salvo.getDataNascimento());
        dados.setGenero(salvo.getGenero());
        dados.setEmail(salvo.getEmail());
        dados.setLogin(salvo.getLogin());

        assertNotNull(service.atualizar(dados));
    }

    @Test
    void atualizarRecusaLoginEEmailDeOutraPessoa() {
        service.cadastrar(usuarioValido());
        Usuario outro = service.cadastrar(segundoUsuario());

        Usuario dados = new Usuario();
        dados.setId(outro.getId());
        dados.setNome("João");
        dados.setDataNascimento(outro.getDataNascimento());
        dados.setGenero(outro.getGenero());
        dados.setEmail("joao@teste.com");
        dados.setLogin("maria.teste"); // já é da Maria
        NegocioException e1 = assertThrows(NegocioException.class, () -> service.atualizar(dados));
        assertEquals("Este login já está em uso.", e1.getMessage());

        dados.setLogin("joao.teste");
        dados.setEmail("maria@teste.com"); // já é da Maria
        NegocioException e2 = assertThrows(NegocioException.class, () -> service.atualizar(dados));
        assertEquals("Este e-mail já está cadastrado.", e2.getMessage());
    }

    @Test
    void atualizarRecusaDadosInvalidosEUsuarioInexistente() {
        Usuario salvo = service.cadastrar(usuarioValido());

        Usuario semNome = new Usuario();
        semNome.setId(salvo.getId());
        semNome.setNome(" ");
        assertThrows(NegocioException.class, () -> service.atualizar(semNome));

        Usuario fantasma = new Usuario();
        fantasma.setId(999L);
        assertThrows(NegocioException.class, () -> service.atualizar(fantasma));
        assertThrows(NegocioException.class, () -> service.atualizar(null));
    }

    @Test
    void alteraASenhaEPassaAAutenticarComANova() {
        Usuario salvo = service.cadastrar(usuarioValido());

        service.alterarSenha(salvo.getId(), "senha1234", "novaSenha99");

        assertNotNull(service.autenticar("maria.teste", "novaSenha99"));
        assertThrows(NegocioException.class, () -> service.autenticar("maria.teste", "senha1234"));
    }

    @Test
    void alterarSenhaRecusaSenhaAtualErradaCurtaOuIgual() {
        Usuario salvo = service.cadastrar(usuarioValido());
        Long id = salvo.getId();

        NegocioException errada = assertThrows(NegocioException.class,
                () -> service.alterarSenha(id, "errada123", "novaSenha99"));
        assertEquals("A senha atual está incorreta.", errada.getMessage());

        assertThrows(NegocioException.class, () -> service.alterarSenha(id, "senha1234", "123"));

        NegocioException igual = assertThrows(NegocioException.class,
                () -> service.alterarSenha(id, "senha1234", "senha1234"));
        assertEquals("A nova senha deve ser diferente da atual.", igual.getMessage());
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