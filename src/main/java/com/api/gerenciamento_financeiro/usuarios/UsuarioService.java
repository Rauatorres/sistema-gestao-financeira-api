package com.api.gerenciamento_financeiro.usuarios;

import com.api.gerenciamento_financeiro.core.exceptions.UsuarioJaCadastradoException;
import com.api.gerenciamento_financeiro.core.exceptions.UsuarioNaoEncontradoException;
import com.api.gerenciamento_financeiro.usuarios.dto.UsuarioCadastroDTO;
import com.api.gerenciamento_financeiro.usuarios.dto.UsuarioDTO;
import com.api.gerenciamento_financeiro.usuarios.dto.UsuarioLoginDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import java.util.Optional;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public ResponseEntity<?> cadastrar(UsuarioCadastroDTO usuarioCadastroDTO) throws UnsupportedEncodingException, NoSuchAlgorithmException {
        if(usuarioRepository.findByNome(usuarioCadastroDTO.nome()).isPresent()){
            throw new UsuarioJaCadastradoException("O nome de usuário já está em uso");
        }

        Usuario novoUsuario = new Usuario();

        novoUsuario.setNome(usuarioCadastroDTO.nome());
        novoUsuario.setSenha(passwordEncoder.encode(usuarioCadastroDTO.senha()));
        usuarioRepository.save(novoUsuario);

        return ResponseEntity.ok(Map.of("message", "Usuário salvo com sucesso!"));
    }

    public ResponseEntity<?> login(UsuarioLoginDTO usuarioReq) throws UnsupportedEncodingException, NoSuchAlgorithmException {
        Optional<Usuario> usuarioFindRes = usuarioRepository.findByNome(usuarioReq.nome());

        ResponseEntity<?> validationError = ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("erro", "Usuário ou senha incorreto/inválido"));

        if(usuarioFindRes.isEmpty()){
            return validationError;
        }

        Usuario usuario = usuarioFindRes.get();

        boolean passwordMatches =  passwordEncoder.matches(usuarioReq.senha(), usuario.getSenha());

        if(!passwordMatches){
            return validationError;
        }

        return ResponseEntity.ok(new UsuarioDTO(usuario.getId(), usuario.getNome()));
    }

    public UsuarioDTO getUsuario(Integer id) throws Exception {
        Usuario usuario = usuarioRepository.findById(id).orElseThrow(() -> new UsuarioNaoEncontradoException("Usuário não encontrado!"));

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
