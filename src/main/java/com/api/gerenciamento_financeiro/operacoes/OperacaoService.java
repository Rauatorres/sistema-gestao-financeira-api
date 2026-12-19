package com.api.gerenciamento_financeiro.operacoes;

import com.api.gerenciamento_financeiro.usuarios.Usuario;
import com.api.gerenciamento_financeiro.usuarios.UsuarioDTO;
import com.api.gerenciamento_financeiro.usuarios.UsuarioRepository;
import com.api.gerenciamento_financeiro.usuarios.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class OperacaoService {
    @Autowired
    private OperacaoRepository operacaoRepository;

    @Autowired
    private UsuarioService usuarioService;

    public Iterable<Operacao> getOperacoes(){
        return operacaoRepository.findAll();
    }

    public String addOperacao(String usuarioId, Integer valor) throws Exception {
        Usuario usuario = usuarioService.getUsuarioInternal(usuarioId);

        LocalDateTime data = LocalDateTime.now();

        Operacao operacao = new Operacao();
        operacao.setValor(valor);
        operacao.setData(data);
        operacao.setUsuario(usuario);

        operacaoRepository.save(operacao);

        return "Operação adicionada com sucesso!";
    }
}
