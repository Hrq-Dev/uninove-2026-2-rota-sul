package br.uni9.rotasul.parceiro.client;

import org.springframework.ws.client.core.support.WebServiceGatewaySupport;

import br.uni9.rotasul.parceiro.gerado.ConsultaEntregaRequest;
import br.uni9.rotasul.parceiro.gerado.ConsultaEntregaResponse;

public class ParceiroClient extends WebServiceGatewaySupport {

    public ConsultaEntregaResponse consultarEntrega(String codigoRastreio) {
        ConsultaEntregaRequest request = new ConsultaEntregaRequest();
        request.setCodigoRastreio(codigoRastreio);
        return (ConsultaEntregaResponse) getWebServiceTemplate().marshalSendAndReceive(request);
    }

    public void apontarPara(String uri) {
        getWebServiceTemplate().setDefaultUri(uri);
    }
}