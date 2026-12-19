package com.api.gerenciamento_financeiro.operacoes;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping(path = "operacao")
public class OperacaoController {
    @Autowired
    private OperacaoService operacaoService;

    @PostMapping
    public @ResponseBody String addOperacao(@RequestParam Integer usuarioId, @RequestParam Integer valor) throws Exception {
        return operacaoService.addOperacao(usuarioId, valor);
    }

    @GetMapping
    public @ResponseBody Iterable<Operacao> getOperacoes(){
        return operacaoService.getOperacoes();
    }
}
