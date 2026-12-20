package com.api.gerenciamento_financeiro.operacoes;

import com.api.gerenciamento_financeiro.operacoes.dto.OperacaoCriarDTO;
import com.api.gerenciamento_financeiro.operacoes.dto.OperacaoDTO;
import com.api.gerenciamento_financeiro.usuarios.Usuario;
import com.api.gerenciamento_financeiro.usuarios.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OperacaoService {
    private final OperacaoRepository operacaoRepository;

    private final UsuarioService usuarioService;

    public OperacaoService(OperacaoRepository operacaoRepository, UsuarioService usuarioService){
        this.operacaoRepository = operacaoRepository;
        this.usuarioService = usuarioService;
    }

    public String addOperacao(OperacaoCriarDTO operacaoCriarDTO) throws Exception {
        Usuario usuario = usuarioService.getUsuarioInternal(operacaoCriarDTO.usuarioId());

        LocalDateTime data = LocalDateTime.now();

        Operacao operacao = new Operacao();
        operacao.setValor(operacaoCriarDTO.valor());
        operacao.setTitulo(operacaoCriarDTO.titulo());
        operacao.setData(data);
        operacao.setUsuario(usuario);

        operacaoRepository.save(operacao);

        return "Operação adicionada com sucesso!";
    }

    public List<OperacaoDTO> getOperacoesPorUsuario(Integer usuarioId){
        return operacaoRepository.findByUsuarioId(usuarioId).stream().map(operacao -> new OperacaoDTO(
                operacao.getId(),
                operacao.getTitulo(),
                operacao.getValor(),
                operacao.getData()
        )).toList();
    }
}
