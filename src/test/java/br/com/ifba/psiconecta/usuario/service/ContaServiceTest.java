package br.com.ifba.psiconecta.usuario.service;

import br.com.ifba.psiconecta.infrastructure.exception.NegocioException;
import br.com.ifba.psiconecta.registrohumor.dao.RegistroHumorIDao;
import br.com.ifba.psiconecta.registrohumor.entity.RegistroHumor;
import br.com.ifba.psiconecta.usuario.dao.PacienteIDao;
import br.com.ifba.psiconecta.usuario.dao.PsicologoIDao;
import br.com.ifba.psiconecta.usuario.dao.UsuarioIDao;
import br.com.ifba.psiconecta.usuario.entity.Paciente;
import br.com.ifba.psiconecta.usuario.entity.Psicologo;
import br.com.ifba.psiconecta.usuario.entity.Usuario;
import br.com.ifba.psiconecta.vinculo.dao.VinculoIDao;
import br.com.ifba.psiconecta.vinculo.entity.StatusVinculo;
import br.com.ifba.psiconecta.vinculo.entity.Vinculo;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ContaServiceTest {

    // registra a ordem das exclusões para conferir que ninguém é apagado antes de quem depende dele
    private final List<String> chamadas = new ArrayList<>();

    private boolean pacienteComVinculoAtivo;
    private boolean psicologoComVinculoAtivo;
    private Paciente perfilPaciente;
    private Psicologo perfilPsicologo;

    private Usuario usuario;
    private ContaService service;

    // só autenticar importa aqui: senha "correta123" é a única aceita
    private final UsuarioIService usuarioFalso = new UsuarioIService() {
        @Override
        public Usuario cadastrar(Usuario u) {
            return u;
        }

        @Override
        public Usuario autenticar(String login, String senha) {
            if (!"correta123".equals(senha)) {
                throw new NegocioException("Login ou senha inválidos.");
            }
            return usuario;
        }

        @Override
        public Usuario buscarPorId(Long id) {
            return usuario;
        }

        @Override
        public Usuario atualizar(Usuario dados) {
            return dados;
        }

        @Override
        public void alterarSenha(Long id, String senhaAtual, String novaSenha) {
        }
    };

    private final UsuarioIDao usuarioDao = new UsuarioIDao() {
        @Override
        public Usuario save(Usuario u) {
            return u;
        }

        @Override
        public Usuario findByLogin(String login) {
            return null;
        }

        @Override
        public boolean existsByLogin(String login) {
            return false;
        }

        @Override
        public boolean existsByEmail(String email) {
            return false;
        }

        @Override
        public boolean existsByCpf(String cpf) {
            return false;
        }

        @Override
        public Usuario findByEmail(String email) {
            return null;
        }

        @Override
        public Optional<Usuario> findById(Long id) {
            return Optional.empty();
        }

        @Override
        public void delete(Usuario u) {
            chamadas.add("usuario");
        }
    };

    private final PacienteIDao pacienteDao = new PacienteIDao() {
        @Override
        public Paciente save(Paciente p) {
            return p;
        }

        @Override
        public void delete(Paciente p) {
            chamadas.add("paciente");
        }

        @Override
        public Paciente findByUsuario(Usuario u) {
            return perfilPaciente;
        }
    };

    private final PsicologoIDao psicologoDao = new PsicologoIDao() {
        @Override
        public Psicologo save(Psicologo p) {
            return p;
        }

        @Override
        public void delete(Psicologo p) {
            chamadas.add("psicologo");
        }

        @Override
        public Psicologo findByUsuario(Usuario u) {
            return perfilPsicologo;
        }

        @Override
        public boolean existsByCrp(String crp) {
            return false;
        }

        @Override
        public List<Psicologo> findByUsuarioNomeContainingIgnoreCaseOrderByUsuarioNomeAsc(String nome) {
            return List.of();
        }
    };

    private final VinculoIDao vinculoDao = new VinculoIDao() {
        @Override
        public Vinculo save(Vinculo v) {
            return v;
        }

        @Override
        public Optional<Vinculo> findById(Long id) {
            return Optional.empty();
        }

        @Override
        public boolean existsByPacienteAndPsicologoAndStatus(Paciente p, Psicologo ps, StatusVinculo s) {
            return false;
        }

        @Override
        public boolean existsByPacienteAndStatus(Paciente p, StatusVinculo s) {
            return pacienteComVinculoAtivo && s == StatusVinculo.ATIVO;
        }

        @Override
        public boolean existsByPsicologoAndStatus(Psicologo ps, StatusVinculo s) {
            return psicologoComVinculoAtivo && s == StatusVinculo.ATIVO;
        }

        @Override
        public void deleteByPaciente(Paciente p) {
            chamadas.add("vinculos-do-paciente");
        }

        @Override
        public void deleteByPsicologo(Psicologo ps) {
            chamadas.add("vinculos-do-psicologo");
        }

        @Override
        public List<Vinculo> findByPacienteOrderByDataSolicitacaoDesc(Paciente p) {
            return List.of();
        }

        @Override
        public List<Vinculo> findByPsicologoOrderByDataSolicitacaoDesc(Psicologo ps) {
            return List.of();
        }
    };

    private final RegistroHumorIDao registroDao = new RegistroHumorIDao() {
        @Override
        public RegistroHumor save(RegistroHumor r) {
            return r;
        }

        @Override
        public Optional<RegistroHumor> findById(Long id) {
            return Optional.empty();
        }

        @Override
        public void deleteById(Long id) {
        }

        @Override
        public void deleteByPaciente(Paciente p) {
            chamadas.add("registros");
        }

        @Override
        public List<RegistroHumor> findByPacienteOrderByDataRegistroDesc(Paciente p) {
            return List.of();
        }
    };

    @BeforeEach
    void preparar() {
        usuario = new Usuario();
        usuario.setId(1L);
        usuario.setLogin("maria.teste");

        perfilPaciente = new Paciente();
        perfilPaciente.setId(5L);
        perfilPsicologo = null;
        pacienteComVinculoAtivo = false;
        psicologoComVinculoAtivo = false;

        service = new ContaService(usuarioFalso, usuarioDao, pacienteDao, psicologoDao, vinculoDao, registroDao);
    }

    @Test
    void excluiPacienteApagandoPrimeiroOQueDependeDele() {
        service.excluirConta(usuario, "correta123");

        assertEquals(List.of("registros", "vinculos-do-paciente", "paciente", "usuario"), chamadas);
    }

    @Test
    void excluiContaComOsDoisPerfis() {
        perfilPsicologo = new Psicologo();
        perfilPsicologo.setId(6L);

        service.excluirConta(usuario, "correta123");

        assertEquals(List.of("registros", "vinculos-do-paciente", "paciente",
                "vinculos-do-psicologo", "psicologo", "usuario"), chamadas);
    }

    @Test
    void recusaSenhaIncorretaENaoApagaNada() {
        NegocioException e = assertThrows(NegocioException.class,
                () -> service.excluirConta(usuario, "errada"));

        assertEquals("Senha incorreta.", e.getMessage());
        assertTrue(chamadas.isEmpty());
    }

    @Test
    void recusaQuandoPacienteTemVinculoAtivo() {
        pacienteComVinculoAtivo = true;

        assertThrows(NegocioException.class, () -> service.excluirConta(usuario, "correta123"));
        assertTrue(chamadas.isEmpty());
    }

    @Test
    void recusaQuandoPsicologoTemPacientesVinculados() {
        perfilPaciente = null;
        perfilPsicologo = new Psicologo();
        perfilPsicologo.setId(6L);
        psicologoComVinculoAtivo = true;

        assertThrows(NegocioException.class, () -> service.excluirConta(usuario, "correta123"));
        assertTrue(chamadas.isEmpty());
    }

    @Test
    void recusaUsuarioNuloOuSemId() {
        assertThrows(NegocioException.class, () -> service.excluirConta(null, "correta123"));
        assertThrows(NegocioException.class, () -> service.excluirConta(new Usuario(), "correta123"));
    }
}
