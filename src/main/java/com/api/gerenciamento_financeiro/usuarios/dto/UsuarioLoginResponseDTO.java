package com.api.gerenciamento_financeiro.usuarios.dto;

public record UsuarioLoginResponseDTO(
        UsuarioDTO usuario,
        String accessToken,
        String tokenType
) {
}
