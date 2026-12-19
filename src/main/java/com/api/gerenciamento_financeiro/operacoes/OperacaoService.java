package com.api.gerenciamento_financeiro.operacoes;

import com.api.gerenciamento_financeiro.usuarios.Usuario;
import com.api.gerenciamento_financeiro.usuarios.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class OperacaoService {
    @Autowired
    private OperacaoRepository operacaoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Iterable<Operacao> getOperacoes(){
        return operacaoRepository.findAll();
    }

    public String addOperacao(Integer usuarioId, Integer valor) throws Exception {
        Optional<Usuario> usuario = usuarioRepository.findById(usuarioId);

        if(usuario.isEmpty()){
            throw new Exception("O usuário não existe!");
        }

        LocalDateTime data = LocalDateTime.now();

        Operacao operacao = new Operacao();
        operacao.setValor(valor);
        operacao.setData(data);
        operacao.setUsuario(usuario.get());

        operacaoRepository.save(operacao);

        return "Operação adicionada com sucesso!";
    }
}
