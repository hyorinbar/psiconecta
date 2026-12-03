package br.com.ifba.psiconecta.infrastructure;

import br.com.ifba.psiconecta.infrastructure.entity.PersistenceEntity;
import br.com.ifba.psiconecta.infrastructure.exception.NegocioException;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

class InfraestruturaBaseTest {

    // classe de teste só para poder instanciar a classe abstrata
    private static class EntidadeFalsa extends PersistenceEntity { }

    @Test
    void idComecaNuloEPodeSerDefinido() {
        EntidadeFalsa entidade = new EntidadeFalsa();
        assertNull(entidade.getId());

        entidade.setId(7L);
        assertEquals(7L, entidade.getId());
    }

    @Test
    void negocioExceptionGuardaAMensagem() {
        NegocioException e = assertThrows(NegocioException.class, () -> {
            throw new NegocioException("Login já existe");
        });
        assertEquals("Login já existe", e.getMessage());
    }
}