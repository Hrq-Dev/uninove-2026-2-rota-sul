package br.uni9.rotasul.rastreamento.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class OcorrenciaCreatorTest {

    @Test
    void registraAtraso() {
        Ocorrencia ocorrencia = new AtrasoOcorrenciaCreator(3).registrar("RS12345");
        assertInstanceOf(OcorrenciaAtraso.class, ocorrencia);
        assertEquals("ATRASO", ocorrencia.getTipo());
    }

    @Test
    void registraExtravio() {
        Ocorrencia ocorrencia = new ExtravioOcorrenciaCreator("Galpao Osasco").registrar("RS99999");
        assertInstanceOf(OcorrenciaExtravio.class, ocorrencia);
        assertEquals("EXTRAVIO", ocorrencia.getTipo());
    }

    @Test
    void recusaCodigoVazio() {
        assertThrows(IllegalArgumentException.class, () -> new AtrasoOcorrenciaCreator(3).registrar(""));
        assertThrows(IllegalArgumentException.class, () -> new ExtravioOcorrenciaCreator("Galpao Osasco").registrar(""));
    }
}