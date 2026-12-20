package com.api.gerenciamento_financeiro.usuarios.dto;

import jakarta.validation.constraints.NotBlank;

public record UsuarioLoginDTO(
        @NotBlank
        String nome,

        @NotBlank
        String senha) {
}
