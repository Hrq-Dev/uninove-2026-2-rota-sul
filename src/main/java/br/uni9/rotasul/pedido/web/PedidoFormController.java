package br.uni9.rotasul.pedido.web;

import java.math.BigDecimal;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.uni9.rotasul.pedido.domain.Pedido;
import br.uni9.rotasul.pedido.service.CalculoDeFreteService;
import br.uni9.rotasul.pedido.service.PedidoService;

@Controller
@RequestMapping("/pedidos/novo")
public class PedidoFormController {

    private final PedidoService pedidoService;
    private final CalculoDeFreteService calculoDeFreteService;

    public PedidoFormController(PedidoService pedidoService, CalculoDeFreteService calculoDeFreteService) {
        this.pedidoService = pedidoService;
        this.calculoDeFreteService = calculoDeFreteService;
    }

    @GetMapping
    public String novo(Model model) {
        model.addAttribute("pedidoForm", new PedidoForm());
        return "pedidos/formulario";
    }

    @PostMapping
    public String registrar(@Valid @ModelAttribute("pedidoForm") PedidoForm form, BindingResult resultado,
            Model model) {
        if (resultado.hasErrors()) {
            return "pedidos/formulario";
        }

        Pedido pedido = new Pedido(form.getCliente(), form.getDescricao(), form.getRegiao());
        Pedido registrado = pedidoService.registrar(pedido);
        BigDecimal frete = calculoDeFreteService.calcular(registrado);

        model.addAttribute("pedido", registrado);
        model.addAttribute("frete", frete);
        return "pedidos/confirmacao";
    }
}