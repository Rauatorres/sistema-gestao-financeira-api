package com.api.gerenciamento_financeiro.core.exceptions;

public class OperacaoNaoEncontradaException extends RuntimeException {
    public OperacaoNaoEncontradaException(String message) {
        super(message);
    }
}
