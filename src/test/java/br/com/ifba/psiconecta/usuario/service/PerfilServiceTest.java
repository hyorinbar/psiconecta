package br.com.ifba.psiconecta.usuario.service;

import br.com.ifba.psiconecta.infrastructure.exception.NegocioException;
import br.com.ifba.psiconecta.usuario.dao.PacienteIDao;
import br.com.ifba.psiconecta.usuario.dao.PsicologoIDao;
import br.com.ifba.psiconecta.usuario.entity.Paciente;
import br.com.ifba.psiconecta.usuario.entity.Psicologo;
import br.com.ifba.psiconecta.usuario.entity.Usuario;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PerfilServiceTest {

    private static class FakePacienteDao implements PacienteIDao {

        final List<Paciente> banco = new ArrayList<>();

        @Override
        public Paciente save(Paciente p) {
            banco.add(p);
            return p;
        }

        @Override
        public void delete(Paciente p) {
            banco.remove(p);
        }

        @Override
        public Paciente findByUsuario(Usuario u) {
            return banco.stream().filter(p -> p.getUsuario() == u).findFirst().orElse(null);
        }
    }

    private static class FakePsicologoDao implements PsicologoIDao {

        final List<Psicologo> banco = new ArrayList<>();

        @Override
        public Psicologo save(Psicologo p) {
            banco.add(p);
            return p;
        }

        @Override
        public void delete(Psicologo p) {
            banco.remove(p);
        }

        @Override
        public Psicologo findByUsuario(Usuario u) {
            return banco.stream().filter(p -> p.getUsuario() == u).findFirst().orElse(null);
        }

        @Override
        public boolean existsByCrp(String crp) {
            return banco.stream().anyMatch(p -> p.getCrp().equals(crp));
        }

        @Override
        public List<Psicologo> findByUsuarioNomeContainingIgnoreCaseOrderByUsuarioNomeAsc(String nome) {
            return new ArrayList<>();
        }
    }

    // service de usuário falso: só devolve o usuário "salvo"
    private final UsuarioIService usuarioFalso = new UsuarioIService() {
        @Override
        public Usuario cadastrar(Usuario u) {
            u.setId(1L);
            return u;
        }

        @Override
        public Usuario autenticar(String login, String senha) {
            return null;
        }

        @Override
        public Usuario buscarPorId(Long id) {
            return null;
        }

        @Override
        public Usuario atualizar(Usuario dados) {
            return dados;
        }

        @Override
        public void alterarSenha(Long id, String senhaAtual, String novaSenha) {
        }
    };

    private FakePacienteDao pacienteDao;
    private FakePsicologoDao psicologoDao;
    private PerfilService service;

    @BeforeEach
    void preparar() {
        pacienteDao = new FakePacienteDao();
        psicologoDao = new FakePsicologoDao();
        service = new PerfilService(usuarioFalso, pacienteDao, psicologoDao);
    }

    @Test
    void cadastraPacienteComPerfil() {
        Paciente p = service.cadastrarPaciente(new Usuario());
        assertNotNull(p.getUsuario());
        assertEquals(1, pacienteDao.banco.size());
    }

    @Test
    void cadastraPsicologoComCrp() {
        Psicologo p = service.cadastrarPsicologo(new Usuario(), " 03/12345 ");
        assertEquals("03/12345", p.getCrp());
    }

    @Test
    void recusaPsicologoSemCrp() {
        NegocioException e = assertThrows(NegocioException.class,
                () -> service.cadastrarPsicologo(new Usuario(), ""));
        assertEquals("O CRP é obrigatório para ser psicólogo.", e.getMessage());
        assertTrue(psicologoDao.banco.isEmpty());
    }

    @Test
    void recusaCrpComFormatoInvalido() {
        assertThrows(NegocioException.class,
                () -> service.cadastrarPsicologo(new Usuario(), "abc"));
    }

    @Test
    void recusaCrpDuplicado() {
        service.cadastrarPsicologo(new Usuario(), "03/12345");
        assertThrows(NegocioException.class,
                () -> service.cadastrarPsicologo(new Usuario(), "03/12345"));
    }

    @Test
    void psicologoPodeAdicionarPerfilDePaciente() {
        Psicologo psicologo = service.cadastrarPsicologo(new Usuario(), "03/12345");
        Usuario conta = psicologo.getUsuario();

        Paciente paciente = service.adicionarPerfilPaciente(conta);

        assertSame(conta, paciente.getUsuario());
    }

    @Test
    void pacienteSoViraPsicologoComCrp() {
        Usuario conta = service.cadastrarPaciente(new Usuario()).getUsuario();

        assertThrows(NegocioException.class, () -> service.adicionarPerfilPsicologo(conta, ""));

        Psicologo psicologo = service.adicionarPerfilPsicologo(conta, "05/54321");
        assertSame(conta, psicologo.getUsuario());
    }

    @Test
    void recusaPerfilDuplicado() {
        Usuario conta = service.cadastrarPaciente(new Usuario()).getUsuario();
        assertThrows(NegocioException.class, () -> service.adicionarPerfilPaciente(conta));
    }
}
