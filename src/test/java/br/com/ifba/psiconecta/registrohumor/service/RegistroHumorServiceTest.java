package br.com.ifba.psiconecta.registrohumor.service;

import br.com.ifba.psiconecta.infrastructure.exception.NegocioException;
import br.com.ifba.psiconecta.registrohumor.dao.RegistroHumorIDao;
import br.com.ifba.psiconecta.registrohumor.entity.Humor;
import br.com.ifba.psiconecta.registrohumor.entity.RegistroHumor;
import br.com.ifba.psiconecta.usuario.entity.Paciente;
import br.com.ifba.psiconecta.usuario.entity.Psicologo;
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
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RegistroHumorServiceTest {

    // DAO falso de registros: guarda em memória, sem banco e sem Spring
    private static class FakeRegistroDao implements RegistroHumorIDao {
        final List<RegistroHumor> banco = new ArrayList<>();
        private long proximoId = 1;

        @Override
        public RegistroHumor save(RegistroHumor r) {
            if (r.getId() == null) {
                r.setId(proximoId++);
                banco.add(r);
            }
            return r;
        }

        @Override
        public Optional<RegistroHumor> findById(Long id) {
            return banco.stream().filter(r -> r.getId().equals(id)).findFirst();
        }

        @Override
        public void deleteById(Long id) {
            banco.removeIf(r -> r.getId().equals(id));
        }

        @Override
        public void deleteByPaciente(Paciente p) {
            banco.removeIf(r -> r.getPaciente().getId().equals(p.getId()));
        }

        @Override
        public List<RegistroHumor> findByPacienteOrderByDataRegistroDesc(Paciente p) {
            return banco.stream().filter(r -> r.getPaciente().getId().equals(p.getId()))
                    .sorted(Comparator.comparing(RegistroHumor::getDataRegistro).reversed()).toList();
        }
    }

    // DAO falso de vínculos: só o método que o service usa responde de verdade
    private static class FakeVinculoDao implements VinculoIDao {
        boolean vinculoAtivo = false;

        @Override
        public boolean existsByPacienteAndPsicologoAndStatus(Paciente p, Psicologo ps, StatusVinculo s) {
            return vinculoAtivo && s == StatusVinculo.ATIVO;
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
        public Vinculo save(Vinculo v) {
            return v;
        }

        @Override
        public Optional<Vinculo> findById(Long id) {
            return Optional.empty();
        }

        @Override
        public boolean existsByPacienteAndStatus(Paciente p, StatusVinculo s) {
            return false;
        }

        @Override
        public List<Vinculo> findByPacienteOrderByDataSolicitacaoDesc(Paciente p) {
            return List.of();
        }

        @Override
        public List<Vinculo> findByPsicologoOrderByDataSolicitacaoDesc(Psicologo ps) {
            return List.of();
        }
    }

    private FakeRegistroDao registroDao;
    private FakeVinculoDao vinculoDao;
    private RegistroHumorService service;
    private Paciente paciente;
    private Paciente outroPaciente;
    private Psicologo psicologo;

    @BeforeEach
    void preparar() {
        registroDao = new FakeRegistroDao();
        vinculoDao = new FakeVinculoDao();
        service = new RegistroHumorService(registroDao, vinculoDao);

        paciente = new Paciente();
        paciente.setId(1L);
        outroPaciente = new Paciente();
        outroPaciente.setId(2L);
        psicologo = new Psicologo();
        psicologo.setId(10L);
    }

    @Test
    void registraComDataEDescricaoSemEspacos() {
        RegistroHumor r = service.registrar(paciente, Humor.BEM, "  dia bom  ");

        assertNotNull(r.getId());
        assertNotNull(r.getDataRegistro());
        assertEquals("dia bom", r.getDescricao());
    }

    @Test
    void descricaoNulaViraTextoVazio() {
        assertEquals("", service.registrar(paciente, Humor.NEUTRO, null).getDescricao());
    }

    @Test
    void recusaRegistroSemPacienteOuSemHumor() {
        assertThrows(NegocioException.class, () -> service.registrar(null, Humor.BEM, "x"));
        NegocioException e = assertThrows(NegocioException.class,
                () -> service.registrar(paciente, null, "x"));
        assertEquals("Selecione como você está se sentindo.", e.getMessage());
    }

    @Test
    void atualizaHumorEDescricao() {
        RegistroHumor r = service.registrar(paciente, Humor.TRISTE, "mal");

        RegistroHumor atualizado = service.atualizar(r.getId(), paciente, Humor.MUITO_BEM, "melhorei");

        assertEquals(Humor.MUITO_BEM, atualizado.getHumor());
        assertEquals("melhorei", atualizado.getDescricao());
        assertEquals(1, registroDao.banco.size());
    }

    @Test
    void naoAtualizaRegistroDeOutroPaciente() {
        RegistroHumor r = service.registrar(paciente, Humor.TRISTE, "mal");

        NegocioException e = assertThrows(NegocioException.class,
                () -> service.atualizar(r.getId(), outroPaciente, Humor.BEM, "invasão"));
        assertEquals("Você não tem permissão para alterar este registro.", e.getMessage());
        assertEquals(Humor.TRISTE, r.getHumor());
    }

    @Test
    void excluiRegistroDoProprioPaciente() {
        RegistroHumor r = service.registrar(paciente, Humor.BEM, "ok");

        service.excluir(r.getId(), paciente);

        assertTrue(registroDao.banco.isEmpty());
    }

    @Test
    void naoExcluiRegistroDeOutroPacienteNemInexistente() {
        RegistroHumor r = service.registrar(paciente, Humor.BEM, "ok");

        assertThrows(NegocioException.class, () -> service.excluir(r.getId(), outroPaciente));
        assertThrows(NegocioException.class, () -> service.excluir(999L, paciente));
        assertEquals(1, registroDao.banco.size());
    }

    @Test
    void listaSoOsRegistrosDoPaciente() {
        service.registrar(paciente, Humor.BEM, "a");
        service.registrar(paciente, Humor.TRISTE, "b");
        service.registrar(outroPaciente, Humor.NEUTRO, "c");

        assertEquals(2, service.listarPorPaciente(paciente).size());
    }

    @Test
    void psicologoSoVeRegistrosComVinculoAtivo() {
        service.registrar(paciente, Humor.BEM, "a");

        assertThrows(NegocioException.class,
                () -> service.listarPorPacienteVinculado(paciente, psicologo));

        vinculoDao.vinculoAtivo = true;
        assertEquals(1, service.listarPorPacienteVinculado(paciente, psicologo).size());
    }
}
