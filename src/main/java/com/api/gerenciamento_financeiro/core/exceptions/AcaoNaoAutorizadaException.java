package com.api.gerenciamento_financeiro.core.exceptions;

public class AcaoNaoAutorizadaException extends RuntimeException {
    public AcaoNaoAutorizadaException(String message) {
        super(message);
    }
}
