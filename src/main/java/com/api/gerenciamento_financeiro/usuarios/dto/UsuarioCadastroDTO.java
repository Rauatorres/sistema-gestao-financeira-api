package com.api.gerenciamento_financeiro.usuarios.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioCadastroDTO(
    @NotBlank
    @Size(min = 3, max = 50)
    String nome,

    @NotBlank
    @Size(min = 8, max = 72)
    String senha
) {
}
