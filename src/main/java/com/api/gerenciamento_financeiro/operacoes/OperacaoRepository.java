package com.api.gerenciamento_financeiro.operacoes;

import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface OperacaoRepository extends CrudRepository<Operacao, Integer> {
    public List<Operacao> findByUsuarioId(Integer id);
    public Optional<Operacao> findByUsuarioIdAndId(Integer usuarioId, Integer id);
}
