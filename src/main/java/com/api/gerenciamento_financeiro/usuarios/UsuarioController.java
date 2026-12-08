package com.api.gerenciamento_financeiro.usuarios;

import com.api.gerenciamento_financeiro.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HexFormat;

@Controller
@RequestMapping(path = "/usuario")
public class UsuarioController {
    @Autowired
    private UsuarioRepository usuarioRepository;

    @PostMapping("/cadastrar")
    public @ResponseBody String cadastrar(@RequestParam String nome, @RequestParam String senha) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        Usuario novoUsuario = new Usuario();

        novoUsuario.setNome(nome);

        String senhaHash = SecurityUtils.toSha256(senha);

        novoUsuario.setSenha(senhaHash);
        usuarioRepository.save(novoUsuario);

        return "Usuário salvo com sucesso!";
    }

    @GetMapping
    public @ResponseBody Iterable<Usuario> getUsuarios(){
        return usuarioRepository.findAll();
    }
}
