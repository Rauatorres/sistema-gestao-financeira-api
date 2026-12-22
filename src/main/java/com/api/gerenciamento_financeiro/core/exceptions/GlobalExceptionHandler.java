package com.api.gerenciamento_financeiro.core.exceptions;

import com.api.gerenciamento_financeiro.core.exceptions.dto.ErrorResponseDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger logger =
            LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(UsuarioNaoEncontradoException.class)
    public ResponseEntity<ErrorResponseDTO> handleUsuarioNaoEncontrado(UsuarioNaoEncontradoException exception){
        HttpStatus status = HttpStatus.NOT_FOUND;

        return ResponseEntity.status(status).body(
                new ErrorResponseDTO(
                        status.value(),
                        "NOT_FOUND",
                        exception.getMessage()
                )
        );
    }

    @ExceptionHandler(UsuarioJaCadastradoException.class)
    public ResponseEntity<ErrorResponseDTO> handleUsuarioJaCadastrado(UsuarioJaCadastradoException exception){
        HttpStatus status = HttpStatus.CONFLICT;

        return ResponseEntity.status(status).body(
                new ErrorResponseDTO(
                        status.value(),
                        "CONFLICT",
                        exception.getMessage()
                )
        );
    }

    @ExceptionHandler(OperacaoNaoEncontradaException.class)
    public ResponseEntity<ErrorResponseDTO> handleOperacaoNaoEncontrada(OperacaoNaoEncontradaException exception){
        HttpStatus status = HttpStatus.NOT_FOUND;

        return ResponseEntity.status(status).body(
                new ErrorResponseDTO(
                        status.value(),
                        status.name(),
                        exception.getMessage()
                )
        );
    }

    @ExceptionHandler(OperacaoEditarInvalidaException.class)
    public ResponseEntity<ErrorResponseDTO> handleOperacaoEditarInvalida(OperacaoEditarInvalidaException exception){
        HttpStatus status = HttpStatus.BAD_REQUEST;

        return ResponseEntity.status(status).body(
                new ErrorResponseDTO(
                        status.value(),
                        status.name(),
                        exception.getMessage()
                )
        );
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorResponseDTO> handleBadCredentials(){
        HttpStatus status = HttpStatus.UNAUTHORIZED;

        return ResponseEntity.status(status).body(
                new ErrorResponseDTO(
                        status.value(),
                        status.name(),
                        "Usuário ou senha incorreto/inválido"
                )
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDTO> handleValidation(
            MethodArgumentNotValidException exception
    ){
        HttpStatus status = HttpStatus.BAD_REQUEST;

        String message = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining("; "));

        return ResponseEntity.status(status).body(
                new ErrorResponseDTO(
                        status.value(),
                        status.name(),
                        message
                )
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> handleGenericException(
            Exception exception
    ){
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;

        return ResponseEntity.status(status).body(new ErrorResponseDTO(
                status.value(),
                status.name(),
                "Ocorreu um erro interno no servidor"
        ));
    }
}
