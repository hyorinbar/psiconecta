package br.com.ifba.psiconecta.infrastructure.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class CpfValidadorTest {

    @Test
    void validaCpfComESemPontuacao() {
        assertTrue(CpfValidador.valido("123.456.789-09"));
        assertTrue(CpfValidador.valido("12345678909"));
    }

    @Test
    void recusaCpfInvalido() {
        assertFalse(CpfValidador.valido("111.111.111-11"));
        assertFalse(CpfValidador.valido("123"));
        assertFalse(CpfValidador.valido(null));
    }

    @Test
    void mascaraEscondeOInicioEOFim() {
        assertEquals("***.456.789-**", CpfValidador.mascarar("123.456.789-09"));
        assertEquals("***.456.789-**", CpfValidador.mascarar("12345678909"));
    }

    @Test
    void mascaraDeCpfIncompletoNaoVazaNada() {
        assertEquals("***.***.***-**", CpfValidador.mascarar("123"));
        assertEquals("***.***.***-**", CpfValidador.mascarar(null));
    }
}
