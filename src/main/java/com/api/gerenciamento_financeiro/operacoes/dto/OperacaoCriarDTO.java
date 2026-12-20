package com.api.gerenciamento_financeiro.operacoes.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record OperacaoCriarDTO(
        @NotBlank
        @Size(max = 100)
        String titulo,

        @NotNull
        @DecimalMin("0.01")
        @Digits(integer = 10, fraction = 2)
        BigDecimal valor,

        @NotNull
        Integer usuarioId
) {
}
