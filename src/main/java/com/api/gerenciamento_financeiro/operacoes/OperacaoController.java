package com.api.gerenciamento_financeiro.operacoes;

import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping(path = "operacao")
public class OperacaoController {
    private final OperacaoService operacaoService;

    public OperacaoController(OperacaoService operacaoService){
        this.operacaoService = operacaoService;
    }

    @PostMapping
    public @ResponseBody String addOperacao(@RequestParam String usuarioId, @RequestParam BigDecimal valor) throws Exception {
        return operacaoService.addOperacao(usuarioId, valor);
    }

    @GetMapping
    public @ResponseBody Iterable<Operacao> getOperacoes(){
        return operacaoService.getOperacoes();
    }
}
