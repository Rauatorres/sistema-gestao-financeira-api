package com.api.gerenciamento_financeiro.operacoes.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record OperacaoDTO(
        Integer id,
        String titulo,
        BigDecimal valor,
        LocalDateTime data
) {
}
