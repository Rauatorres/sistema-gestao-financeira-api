package com.api.gerenciamento_financeiro.operacoes;

import com.api.gerenciamento_financeiro.core.exceptions.AcaoNaoAutorizadaException;
import com.api.gerenciamento_financeiro.core.exceptions.OperacaoNaoEncontradaException;
import com.api.gerenciamento_financeiro.operacoes.dto.*;
import com.api.gerenciamento_financeiro.usuarios.Usuario;
import com.api.gerenciamento_financeiro.usuarios.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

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

    public ResponseEntity<?> addOperacao(OperacaoCriarDTO operacaoCriarDTO, Integer usuarioId) {
        Usuario usuario = usuarioService.getUsuarioInternal(usuarioId);

        LocalDateTime data = LocalDateTime.now();

        Operacao operacao = new Operacao();
        operacao.setValor(operacaoCriarDTO.valor());
        operacao.setTitulo(operacaoCriarDTO.titulo());
        operacao.setData(data);
        operacao.setUsuario(usuario);

        operacaoRepository.save(operacao);

        return ResponseEntity.ok(new OperacaoCriarResponseDTO(
                "Operação adicionada com sucesso!",
                new OperacaoDTO(
                        operacao.getId(),
                        operacao.getTitulo(),
                        operacao.getValor(),
                        operacao.getData()
                )
        ));
    }

    public List<OperacaoDTO> getOperacoesPorUsuario(Integer usuarioId){
        return operacaoRepository.findByUsuarioId(usuarioId).stream().map(operacao -> new OperacaoDTO(
                operacao.getId(),
                operacao.getTitulo(),
                operacao.getValor(),
                operacao.getData()
        )).toList();
    }

    public ResponseEntity<?> deleteOperacao(Integer operacaoId, Integer usuarioId){
        Operacao operacao = operacaoRepository.findByUsuarioIdAndId(usuarioId, operacaoId).orElseThrow(
                () -> new AcaoNaoAutorizadaException("A operação não existe no banco de dados do usuário")
        );

        String titulo = operacao.getTitulo();

        operacaoRepository.delete(operacao);

        return ResponseEntity.ok(new OperacaoDeletarResponseDTO(
                "Operação deletada com sucesso!",
                operacaoId,
                titulo
        ));
    }

    public ResponseEntity<?> updateOperacao(Integer operacaoId, Integer usuarioId, OperacaoEditarDTO operacaoEditarDTO){
        Operacao operacao = operacaoRepository.findByUsuarioIdAndId(usuarioId, operacaoId).orElseThrow(
                () -> new AcaoNaoAutorizadaException("A operação não existe no banco de dados do usuário")
        );


        if(operacaoEditarDTO.titulo() != null && !operacaoEditarDTO.titulo().isBlank()){
            operacao.setTitulo(operacaoEditarDTO.titulo());
        }

        if(operacaoEditarDTO.valor() != null){
            operacao.setValor(operacaoEditarDTO.valor());
        }

        operacaoRepository.save(operacao);

        return ResponseEntity.ok(new OperacaoEditarResponseDTO(
                "Operação atualizada com sucesso!",
                new OperacaoDTO(
                        operacao.getId(),
                        operacao.getTitulo(),
                        operacao.getValor(),
                        operacao.getData()
                )
        ));
    }
}
