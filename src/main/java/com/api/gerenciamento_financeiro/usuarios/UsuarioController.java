package com.api.gerenciamento_financeiro.usuarios;

import com.api.gerenciamento_financeiro.usuarios.dto.UsuarioCadastroDTO;
import com.api.gerenciamento_financeiro.usuarios.dto.UsuarioDTO;
import com.api.gerenciamento_financeiro.usuarios.dto.UsuarioLoginDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;

@RestController
@RequestMapping(path = "/usuario")
public class UsuarioController {
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    @PostMapping("/cadastrar")
    public ResponseEntity<?> cadastrar(@Valid @RequestBody UsuarioCadastroDTO usuarioCadastroDTO) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        return usuarioService.cadastrar(usuarioCadastroDTO);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody UsuarioLoginDTO usuarioLoginDTO) throws UnsupportedEncodingException, NoSuchAlgorithmException {
        return usuarioService.login(usuarioLoginDTO);
    }

    @GetMapping("/{id}")
    public UsuarioDTO getUsuario(@PathVariable Integer id) throws Exception {
        return usuarioService.getUsuario(id);
    }
}
