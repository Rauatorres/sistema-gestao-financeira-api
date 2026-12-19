package com.api.gerenciamento_financeiro.usuarios;

import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface UsuarioRepository extends CrudRepository<Usuario, Integer> {
    List<Usuario> findByNome(String nome);
    List<Usuario> findById(String id);
}
