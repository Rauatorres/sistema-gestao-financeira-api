package com.api.gerenciamento_financeiro.operacoes.dto;

import org.jspecify.annotations.Nullable;

import java.math.BigDecimal;

public record OperacaoEditarDTO(
        @Nullable
        String titulo,

        @Nullable
        BigDecimal valor
) {
}
