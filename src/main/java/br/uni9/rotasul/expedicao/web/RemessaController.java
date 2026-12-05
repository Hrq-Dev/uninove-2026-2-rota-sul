package br.uni9.rotasul.expedicao.web;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.uni9.rotasul.expedicao.domain.Remessa;
import br.uni9.rotasul.expedicao.service.RemessaService;

@RestController
@RequestMapping("/remessas")
public class RemessaController {

    private final RemessaService remessaService;

    public RemessaController(RemessaService remessaService) {
        this.remessaService = remessaService;
    }

    @GetMapping(value = "/{id}", produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    public Remessa buscarPorId(@PathVariable Long id) {
        return remessaService.buscarPorId(id);
    }
}