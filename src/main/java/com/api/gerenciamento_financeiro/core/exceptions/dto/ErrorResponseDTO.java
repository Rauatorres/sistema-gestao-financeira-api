package com.api.gerenciamento_financeiro.core.exceptions.dto;

public record ErrorResponseDTO(
        int status,
        String error,
        String message
) {
}
