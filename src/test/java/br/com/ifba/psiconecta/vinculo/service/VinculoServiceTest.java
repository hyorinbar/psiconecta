package br.com.ifba.psiconecta.vinculo.service;

import br.com.ifba.psiconecta.infrastructure.exception.NegocioException;
import br.com.ifba.psiconecta.usuario.dao.PsicologoIDao;
import br.com.ifba.psiconecta.usuario.entity.Paciente;
import br.com.ifba.psiconecta.usuario.entity.Psicologo;
import br.com.ifba.psiconecta.usuario.entity.Usuario;
import br.com.ifba.psiconecta.vinculo.dao.VinculoIDao;
import br.com.ifba.psiconecta.vinculo.entity.StatusVinculo;
import br.com.ifba.psiconecta.vinculo.entity.Vinculo;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class VinculoServiceTest {

    private static class FakeVinculoDao implements VinculoIDao {

        final List<Vinculo> banco = new ArrayList<>();
        private long proximoId = 1;

        @Override
        public Vinculo save(Vinculo v) {
            if (v.getId() == null) {
                v.setId(proximoId++);
                banco.add(v);
            }
            return v;
        }

        @Override
        public Optional<Vinculo> findById(Long id) {
            return banco.stream().filter(v -> v.getId().equals(id)).findFirst();
        }

        @Override
        public boolean existsByPacienteAndPsicologoAndStatus(Paciente p, Psicologo ps, StatusVinculo s) {
            return banco.stream().anyMatch(v -> v.getPaciente().getId().equals(p.getId())
                    && v.getPsicologo().getId().equals(ps.getId()) && v.getStatus() == s);
        }

        @Override
        public boolean existsByPsicologoAndStatus(Psicologo ps, StatusVinculo s) {
            return false;
        }

        @Override
        public void deleteByPaciente(Paciente p) {
        }

        @Override
        public void deleteByPsicologo(Psicologo ps) {
        }

        @Override
        public boolean existsByPacienteAndStatus(Paciente p, StatusVinculo s) {
            return banco.stream().anyMatch(v -> v.getPaciente().getId().equals(p.getId()) && v.getStatus() == s);
        }

        @Override
        public List<Vinculo> findByPacienteOrderByDataSolicitacaoDesc(Paciente p) {
            return banco.stream().filter(v -> v.getPaciente().getId().equals(p.getId()))
                    .sorted(Comparator.comparing(Vinculo::getDataSolicitacao).reversed()).toList();
        }

        @Override
        public List<Vinculo> findByPsicologoOrderByDataSolicitacaoDesc(Psicologo ps) {
            return banco.stream().filter(v -> v.getPsicologo().getId().equals(ps.getId()))
                    .sorted(Comparator.comparing(Vinculo::getDataSolicitacao).reversed()).toList();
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
            return null;
        }

        @Override
        public boolean existsByCrp(String crp) {
            return false;
        }

        @Override
        public List<Psicologo> findByUsuarioNomeContainingIgnoreCaseOrderByUsuarioNomeAsc(String nome) {
            return banco.stream()
                    .filter(p -> p.getUsuario().getNome().toLowerCase().contains(nome.toLowerCase()))
                    .sorted(Comparator.comparing((Psicologo p) -> p.getUsuario().getNome().toLowerCase()))
                    .toList();
        }
    }

    private FakePsicologoDao psicologoDao;
    private VinculoService service;

    private Paciente paciente(long id, long usuarioId) {
        Usuario u = new Usuario();
        u.setId(usuarioId);
        Paciente p = new Paciente();
        p.setId(id);
        p.setUsuario(u);
        return p;
    }

    private Psicologo psicologo(long id, long usuarioId, String nome) {
        Usuario u = new Usuario();
        u.setId(usuarioId);
        u.setNome(nome);
        Psicologo p = new Psicologo();
        p.setId(id);
        p.setUsuario(u);
        return p;
    }

    @BeforeEach
    void preparar() {
        psicologoDao = new FakePsicologoDao();
        service = new VinculoService(new FakeVinculoDao(), psicologoDao);
    }

    @Test
    void solicitaCriaVinculoPendente() {
        Vinculo v = service.solicitar(paciente(1, 10), psicologo(1, 20, "Ana"));
        assertEquals(StatusVinculo.PENDENTE, v.getStatus());
        assertNotNull(v.getDataSolicitacao());
    }

    @Test
    void ninguemSeVinculaASiMesmo() {
        // mesma conta (usuário 10) com perfil de paciente e de psicólogo
        assertThrows(NegocioException.class,
                () -> service.solicitar(paciente(1, 10), psicologo(1, 10, "Ana")));
    }

    @Test
    void recusaSolicitacaoDuplicada() {
        Paciente p = paciente(1, 10);
        Psicologo ps = psicologo(1, 20, "Ana");
        service.solicitar(p, ps);
        assertThrows(NegocioException.class, () -> service.solicitar(p, ps));
    }

    @Test
    void psicologoAceitaEVinculoFicaAtivo() {
        Psicologo ps = psicologo(1, 20, "Ana");
        Vinculo v = service.solicitar(paciente(1, 10), ps);

        Vinculo aceito = service.aceitar(v.getId(), ps);

        assertEquals(StatusVinculo.ATIVO, aceito.getStatus());
        assertNotNull(aceito.getDataResposta());
    }

    @Test
    void psicologoRecusa() {
        Psicologo ps = psicologo(1, 20, "Ana");
        Vinculo v = service.solicitar(paciente(1, 10), ps);
        assertEquals(StatusVinculo.RECUSADO, service.recusar(v.getId(), ps).getStatus());
    }

    @Test
    void outroPsicologoNaoPodeGerenciar() {
        Vinculo v = service.solicitar(paciente(1, 10), psicologo(1, 20, "Ana"));
        Psicologo intruso = psicologo(2, 30, "Bruno");

        NegocioException e = assertThrows(NegocioException.class, () -> service.aceitar(v.getId(), intruso));
        assertEquals("Você não tem permissão para gerenciar este vínculo.", e.getMessage());
    }

    @Test
    void soAceitaSolicitacaoPendente() {
        Psicologo ps = psicologo(1, 20, "Ana");
        Vinculo v = service.solicitar(paciente(1, 10), ps);
        service.aceitar(v.getId(), ps);
        assertThrows(NegocioException.class, () -> service.aceitar(v.getId(), ps));
    }

    @Test
    void pacienteComVinculoAtivoNaoSolicitaOutro() {
        Paciente p = paciente(1, 10);
        Psicologo ana = psicologo(1, 20, "Ana");
        Vinculo v = service.solicitar(p, ana);
        service.aceitar(v.getId(), ana);

        assertThrows(NegocioException.class, () -> service.solicitar(p, psicologo(2, 30, "Bruno")));
    }

    @Test
    void encerraSomenteVinculoAtivo() {
        Psicologo ps = psicologo(1, 20, "Ana");
        Vinculo v = service.solicitar(paciente(1, 10), ps);

        assertThrows(NegocioException.class, () -> service.encerrar(v.getId(), ps)); // ainda pendente

        service.aceitar(v.getId(), ps);
        assertEquals(StatusVinculo.ENCERRADO, service.encerrar(v.getId(), ps).getStatus());
    }

    @Test
    void buscaPsicologosPeloNome() {
        psicologoDao.save(psicologo(1, 20, "Carla Souza"));
        psicologoDao.save(psicologo(2, 30, "Ana Lima"));
        psicologoDao.save(psicologo(3, 40, "Bruno Alves"));

        assertEquals(1, service.buscarPsicologos("souza").size());
        assertEquals("Ana Lima", service.buscarPsicologos("ANA").get(0).getUsuario().getNome());
        assertEquals(0, service.buscarPsicologos("zzz").size());
    }

    @Test
    void buscaExigeUmNomeParaPesquisar() {
        psicologoDao.save(psicologo(1, 20, "Ana Lima"));

        assertThrows(NegocioException.class, () -> service.buscarPsicologos(""));
        assertThrows(NegocioException.class, () -> service.buscarPsicologos("   "));
        assertThrows(NegocioException.class, () -> service.buscarPsicologos("a"));
    }
}
