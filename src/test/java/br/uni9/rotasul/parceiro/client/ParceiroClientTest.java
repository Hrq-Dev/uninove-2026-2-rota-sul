package br.uni9.rotasul.parceiro.client;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ParceiroClientTest {

    @LocalServerPort
    int porta;

    @Autowired
    ParceiroClient parceiroClient;

    @Test
    void devolveEmTransitoParaCodigoDaRotaSul() {
        parceiroClient.apontarPara("http://localhost:" + porta + "/ws");
        assertEquals("EM_TRANSITO", parceiroClient.consultarEntrega("RS12345").getSituacao());
    }

    @Test
    void devolveDesconhecidoParaCodigoForaDoPadrao() {
        parceiroClient.apontarPara("http://localhost:" + porta + "/ws");
        assertEquals("DESCONHECIDO", parceiroClient.consultarEntrega("XX999").getSituacao());
    }
}