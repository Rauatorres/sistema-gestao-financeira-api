package com.api.gerenciamento_financeiro.usuarios;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;

    private PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    public String cadastrar(String nome, String senha) throws UnsupportedEncodingException, NoSuchAlgorithmException {
        Usuario novoUsuario = new Usuario();

        novoUsuario.setNome(nome);

        novoUsuario.setSenha(passwordEncoder().encode(senha));
        usuarioRepository.save(novoUsuario);

        return "Usuário salvo com sucesso!";
    }

    public ResponseEntity<?> login(String nome, String senha) throws UnsupportedEncodingException, NoSuchAlgorithmException {
        List<Usuario> usuarioFindRes = usuarioRepository.findByNome(nome);

        if(usuarioFindRes.isEmpty()){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("erro", "Usuário não encontrado"));
        }

        Usuario usuario = usuarioFindRes.getFirst();

        boolean passwordMatches =  passwordEncoder().matches(senha, usuario.getSenha());

        if(!passwordMatches){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("erro", "Senha incorreta"));
        }

        return ResponseEntity.ok(new UsuarioDTO(usuario.getId(), usuario.getNome()));
    }

    public UsuarioDTO getUsuario(String id) throws Exception {
        Optional<Usuario> usuarioRes = usuarioRepository.findById(Integer.parseInt(id));

        if(usuarioRes.isEmpty()){
            throw new Exception("Usuário não encontrado!");
        }

        Usuario usuario = usuarioRes.get();

        return new UsuarioDTO(usuario.getId(), usuario.getNome());
    }

    public Usuario getUsuarioInternal(String id) throws Exception{
        Optional<Usuario> usuarioRes = usuarioRepository.findById(Integer.parseInt(id));

        if(usuarioRes.isEmpty()){
            throw new Exception("Usuário não encontrado!");
        }

        return usuarioRes.get();
    }
}
