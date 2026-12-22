package com.api.gerenciamento_financeiro.operacoes.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Size;
import org.jspecify.annotations.Nullable;

import java.math.BigDecimal;

public record OperacaoEditarDTO(
        @Size(max=100)
        String titulo,

        @DecimalMin("0.01")
        @Digits(integer = 10, fraction = 2)
        BigDecimal valor
) {
}
