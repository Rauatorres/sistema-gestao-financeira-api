package com.api.gerenciamento_financeiro.operacoes;

import com.api.gerenciamento_financeiro.operacoes.dto.OperacaoCriarDTO;
import com.api.gerenciamento_financeiro.operacoes.dto.OperacaoDTO;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "operacao")
public class OperacaoController {
    private final OperacaoService operacaoService;

    public OperacaoController(OperacaoService operacaoService){
        this.operacaoService = operacaoService;
    }

    @PostMapping
    public String addOperacao(
            @Valid @RequestBody OperacaoCriarDTO operacaoCriarDTO,
            @AuthenticationPrincipal Jwt jwt){
        Integer usuarioId = Integer.valueOf(jwt.getSubject());
        return operacaoService.addOperacao(operacaoCriarDTO, usuarioId);
    }

    @GetMapping
    public List<OperacaoDTO> getOperacoesPorUsuario(@AuthenticationPrincipal Jwt jwt){
        Integer usuarioId = Integer.valueOf(jwt.getSubject());
        return operacaoService.getOperacoesPorUsuario(usuarioId);
    }

}
