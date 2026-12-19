package com.api.gerenciamento_financeiro.usuarios;

import com.api.gerenciamento_financeiro.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

    public String cadastrar(String nome, String senha) throws UnsupportedEncodingException, NoSuchAlgorithmException {
        Usuario novoUsuario = new Usuario();

        novoUsuario.setNome(nome);

        String senhaHash = SecurityUtils.toSha256(senha);

        novoUsuario.setSenha(senhaHash);
        usuarioRepository.save(novoUsuario);

        return "Usuário salvo com sucesso!";
    }

    public ResponseEntity<?> login(String nome, String senha) throws UnsupportedEncodingException, NoSuchAlgorithmException {
        String senhaHash = SecurityUtils.toSha256(senha);

        List<Usuario> usuarioFindRes = usuarioRepository.findByNomeAndSenha(nome, senhaHash);

        if(usuarioFindRes.isEmpty()){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("erro", "Nome de usuário ou senha incorretos"));
        }

        Usuario usuario = usuarioFindRes.getFirst();

        return ResponseEntity.ok(new UsuarioLoginDTO(usuario.getId(), usuario.getNome()));
    }

    public Iterable<Usuario> getUsuarios(){
        return usuarioRepository.findAll();
    }

    public Usuario getUsuario(String id) throws Exception {
        Optional<Usuario> usuario = usuarioRepository.findById(Integer.parseInt(id));

        if(usuario.isEmpty()){
            throw new Exception("Usuário não encontrado!");
        }

        return usuario.get();
    }
}
