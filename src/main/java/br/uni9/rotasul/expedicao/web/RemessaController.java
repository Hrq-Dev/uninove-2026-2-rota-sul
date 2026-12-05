package br.uni9.rotasul.expedicao.web;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.uni9.rotasul.expedicao.domain.Remessa;
import br.uni9.rotasul.expedicao.service.RemessaService;
import br.uni9.rotasul.parceiro.client.ParceiroClient;
import br.uni9.rotasul.parceiro.gerado.ConsultaEntregaResponse;

@RestController
@RequestMapping("/remessas")
public class RemessaController {

    private final RemessaService remessaService;

    private final ParceiroClient parceiroClient;

    public RemessaController(RemessaService remessaService, ParceiroClient parceiroClient) {
        this.parceiroClient = parceiroClient;
        this.remessaService = remessaService;
    }

    @GetMapping(value = "/{id}", produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    public Remessa buscarPorId(@PathVariable Long id) {
        return remessaService.buscarPorId(id);
    }

    @GetMapping("/{id}/situacao-parceiro")
    public ConsultaEntregaResponse situacaoNoParceiro(@PathVariable Long id) {
        return parceiroClient.consultarEntrega(remessaService.buscarPorId(id).getCodigoRastreio());
    }
}
