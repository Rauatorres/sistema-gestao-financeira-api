package com.api.gerenciamento_financeiro.operacoes;

import com.api.gerenciamento_financeiro.operacoes.dto.OperacaoCriarDTO;
import com.api.gerenciamento_financeiro.operacoes.dto.OperacaoDTO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping(path = "operacao")
public class OperacaoController {
    private final OperacaoService operacaoService;

    public OperacaoController(OperacaoService operacaoService){
        this.operacaoService = operacaoService;
    }

    @PostMapping
    public String addOperacao(@Valid @RequestBody OperacaoCriarDTO operacaoCriarDTO) throws Exception {
        return operacaoService.addOperacao(operacaoCriarDTO);
    }

    @GetMapping("/usuario/{id}")
    public List<OperacaoDTO> getOperacoesPorUsuario(@PathVariable Integer id){
        return operacaoService.getOperacoesPorUsuario(id);
    }

}
