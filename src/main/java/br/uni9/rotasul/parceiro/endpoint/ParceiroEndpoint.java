package br.uni9.rotasul.parceiro.endpoint;

import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.GregorianCalendar;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import br.uni9.rotasul.parceiro.gerado.ConsultaEntregaRequest;
import br.uni9.rotasul.parceiro.gerado.ConsultaEntregaResponse;

// Simula o parceiro legado dentro do proprio fork.
@Endpoint
public class ParceiroEndpoint {

    private static final String NAMESPACE = "http://rotasul.uni9.br/parceiro";

    @PayloadRoot(namespace = NAMESPACE, localPart = "consultaEntregaRequest")
    @ResponsePayload
    public ConsultaEntregaResponse consultarEntrega(@RequestPayload ConsultaEntregaRequest request)
            throws DatatypeConfigurationException {
        ConsultaEntregaResponse response = new ConsultaEntregaResponse();
        String codigo = request.getCodigoRastreio();
        response.setSituacao(codigo != null && codigo.startsWith("RS") ? "EM_TRANSITO" : "DESCONHECIDO");
        response.setPrevisaoEntrega(converter(LocalDate.now().plusDays(3)));
        return response;
    }

    private XMLGregorianCalendar converter(LocalDate data) throws DatatypeConfigurationException {
        GregorianCalendar calendario = GregorianCalendar.from(data.atStartOfDay(ZoneOffset.UTC));
        return DatatypeFactory.newInstance().newXMLGregorianCalendar(calendario);
    }
}