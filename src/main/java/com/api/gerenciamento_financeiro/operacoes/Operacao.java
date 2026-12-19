package com.api.gerenciamento_financeiro.operacoes;

import com.api.gerenciamento_financeiro.usuarios.Usuario;
import jakarta.persistence.*;
import org.jspecify.annotations.Nullable;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
public class Operacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private @Nullable Integer id;

    private Integer valor;

    private LocalDateTime data;

    public Integer getValor() {
        return valor;
    }

    public LocalDateTime getData() {
        return data;
    }

    public void setData(LocalDateTime data) {
        this.data = data;
    }

    public void setValor(Integer valor) {
        this.valor = valor;
    }


    @ManyToOne(optional = false, cascade = CascadeType.ALL)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    public void setUsuario(Usuario usuario){
        this.usuario = usuario;
    }
}
