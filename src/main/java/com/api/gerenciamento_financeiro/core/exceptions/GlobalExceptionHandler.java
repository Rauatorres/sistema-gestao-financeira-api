package com.api.gerenciamento_financeiro.core.exceptions;

import com.api.gerenciamento_financeiro.core.exceptions.dto.ErrorResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(UsuarioNaoEncontradoException.class)
    public ResponseEntity<?> handleUsuarioNaoEncontrado(UsuarioNaoEncontradoException exception){
        HttpStatus status = HttpStatus.NOT_FOUND;

        return ResponseEntity.status(status).body(
                new ErrorResponseDTO(
                        status.value(),
                        "NOT_FOUND",
                        "O usuário não foi encontrado"
                )
        );
    }

    @ExceptionHandler(UsuarioJaCadastradoException.class)
    public ResponseEntity<?> handleUsuarioJaCadastrado(UsuarioJaCadastradoException exception){
        HttpStatus status = HttpStatus.CONFLICT;

        return ResponseEntity.status(status).body(
                new ErrorResponseDTO(
                        status.value(),
                        "CONFLICT",
                        "O nome de usuário já está em uso"
                )
        );
    }
}
