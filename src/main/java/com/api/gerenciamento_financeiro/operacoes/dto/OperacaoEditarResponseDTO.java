package com.api.gerenciamento_financeiro.operacoes.dto;

public record OperacaoEditarResponseDTO(
        String message,
        OperacaoDTO operacao
) {
}
