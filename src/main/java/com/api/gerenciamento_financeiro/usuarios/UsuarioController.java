package com.api.gerenciamento_financeiro.usuarios;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.*;

@Controller
@RequestMapping(path = "/usuario")
public class UsuarioController {
    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/cadastrar")
    public @ResponseBody String cadastrar(@RequestParam String nome, @RequestParam String senha) throws NoSuchAlgorithmException, UnsupportedEncodingException {

        return usuarioService.cadastrar(nome, senha);
    }

    @PostMapping("/login")
    public @ResponseBody ResponseEntity<?> login(@RequestParam String nome, @RequestParam String senha) throws Exception {
        return usuarioService.login(nome, senha);
    }

    @GetMapping
    public @ResponseBody Iterable<Usuario> getUsuarios(){
        return usuarioService.getUsuarios();
    }

    @GetMapping("/{id}")
    public @ResponseBody Usuario getUsuario(@PathVariable String id) throws Exception {
        return usuarioService.getUsuario(id);
    }
}
