package com.api.gerenciamento_financeiro.usuarios;

import com.api.gerenciamento_financeiro.core.exceptions.UsuarioJaCadastradoException;
import com.api.gerenciamento_financeiro.core.exceptions.UsuarioNaoEncontradoException;
import com.api.gerenciamento_financeiro.core.security.JwtService;
import com.api.gerenciamento_financeiro.usuarios.dto.UsuarioCadastroDTO;
import com.api.gerenciamento_financeiro.usuarios.dto.UsuarioDTO;
import com.api.gerenciamento_financeiro.usuarios.dto.UsuarioLoginDTO;
import com.api.gerenciamento_financeiro.usuarios.dto.UsuarioLoginResponseDTO;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Map;
import java.util.Optional;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtService jwtService) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public ResponseEntity<?> cadastrar(UsuarioCadastroDTO usuarioCadastroDTO) {
        if(usuarioRepository.findByNome(usuarioCadastroDTO.nome()).isPresent()){
            throw new UsuarioJaCadastradoException("O nome de usuário já está em uso");
        }

        Usuario novoUsuario = new Usuario();

        novoUsuario.setNome(usuarioCadastroDTO.nome());
        novoUsuario.setSenha(passwordEncoder.encode(usuarioCadastroDTO.senha()));
        usuarioRepository.save(novoUsuario);

        return ResponseEntity.ok(Map.of("message", "Usuário salvo com sucesso!"));
    }

    public ResponseEntity<?> login(UsuarioLoginDTO usuarioReq) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        usuarioReq.nome(),
                        usuarioReq.senha()
                )
        );

        Usuario usuario = usuarioRepository.findByNome(authentication.getName()).orElseThrow(
                () -> new UsuarioNaoEncontradoException("Usuário não encontrado")
        );

        String accessToken = jwtService.generateToken(usuario.getId());

        ResponseCookie cookie = ResponseCookie.from("token", accessToken)
                .httpOnly(true)
                .secure(false)
                .path("/")
                .maxAge(Duration.ofMinutes(30))
                .sameSite("Strict")
                .build();

        UsuarioLoginResponseDTO response = new UsuarioLoginResponseDTO(
                new UsuarioDTO(usuario.getId(), usuario.getNome())
        );

        return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE, cookie.toString()).body(response);

    }

    public UsuarioDTO getUsuario(Integer id) {
        Usuario usuario = usuarioRepository.findById(id).orElseThrow(
                () -> new UsuarioNaoEncontradoException("Usuário não encontrado!")
        );

        return new UsuarioDTO(usuario.getId(), usuario.getNome());
    }

    public Usuario getUsuarioInternal(Integer id) {
        return usuarioRepository.findById(id).orElseThrow(
                () -> new UsuarioNaoEncontradoException("Usuário não encontrado")
        );
    }
}
