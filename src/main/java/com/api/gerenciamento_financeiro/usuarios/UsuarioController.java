package com.api.gerenciamento_financeiro.usuarios;

import com.api.gerenciamento_financeiro.usuarios.dto.UsuarioCadastroDTO;
import com.api.gerenciamento_financeiro.usuarios.dto.UsuarioDTO;
import com.api.gerenciamento_financeiro.usuarios.dto.UsuarioLoginDTO;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;

@RestController
@RequestMapping(path = "/usuario")
public class UsuarioController {
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    @PostMapping("/cadastrar")
    public ResponseEntity<?> cadastrar(@Valid @RequestBody UsuarioCadastroDTO usuarioCadastroDTO) {
        return usuarioService.cadastrar(usuarioCadastroDTO);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody UsuarioLoginDTO usuarioLoginDTO) {
        return usuarioService.login(usuarioLoginDTO);
    }

    @GetMapping("/me")
    public UsuarioDTO getUsuario(@AuthenticationPrincipal Jwt jwt) {
        Integer id = Integer.valueOf(jwt.getSubject());
        return usuarioService.getUsuario(id);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(){
        ResponseCookie cookieLimpo = ResponseCookie.from("token", "")
                .httpOnly(true)
                .secure(false)
                .path("/")
                .maxAge(Duration.ZERO)
                .sameSite("Strict")
                .build();

        return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE, cookieLimpo.toString()).build();
    }
}
