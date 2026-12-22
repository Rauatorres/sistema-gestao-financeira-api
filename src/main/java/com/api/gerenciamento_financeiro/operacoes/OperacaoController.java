package com.api.gerenciamento_financeiro.operacoes;

import com.api.gerenciamento_financeiro.operacoes.dto.OperacaoCriarDTO;
import com.api.gerenciamento_financeiro.operacoes.dto.OperacaoDTO;
import com.api.gerenciamento_financeiro.operacoes.dto.OperacaoEditarDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<?> addOperacao(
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

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteOperacao(
            @PathVariable Integer id,
            @AuthenticationPrincipal Jwt jwt
    ){
        Integer usuarioId = Integer.valueOf(jwt.getSubject());
        return  operacaoService.deleteOperacao(id, usuarioId);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> updateOperacao(
            @PathVariable Integer id,
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody OperacaoEditarDTO operacaoEditarDTO
            ){
        Integer usuarioId = Integer.valueOf(jwt.getSubject());
        return operacaoService.updateOperacao(id, usuarioId, operacaoEditarDTO);
    }
}
