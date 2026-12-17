package com.api.gerenciamento_financeiro.usuarios;

import com.api.gerenciamento_financeiro.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;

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

    @PostMapping("/login")
    public @ResponseBody ResponseEntity<?> login(@RequestParam String nome, @RequestParam String senha) throws Exception {
        String senhaHash = SecurityUtils.toSha256(senha);

        List<Usuario> usuarioFindRes = usuarioRepository.findByNomeAndSenha(nome, senhaHash);

        if(usuarioFindRes.isEmpty()){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("erro", "Nome de usuário ou senha incorretos"));
        }

        Usuario usuario = usuarioFindRes.getFirst();

        return ResponseEntity.ok(new UsuarioLoginDTO(usuario.getId(), usuario.getNome()));
    }

    @GetMapping
    public @ResponseBody Iterable<Usuario> getUsuarios(){
        return usuarioRepository.findAll();
    }

    @GetMapping("/{id}")
    public @ResponseBody Usuario getUsuario(@PathVariable String id) throws Exception {
        Optional<Usuario> usuario = usuarioRepository.findById(Integer.parseInt(id));

        if(usuario.isEmpty()){
        throw new Exception("Usuário não encontrado!");
        }

        return usuario.get();
    }
}
