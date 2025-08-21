package com.raphael.financeiro.domain.loja;

import com.raphael.financeiro.domain.produto.Produto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "loja")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Loja {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private Double caixa;
    private Double lucro;
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, mappedBy = "loja")
    private List<Produto> produtos = new ArrayList<>();

    @PrePersist
    protected void setLucro() {
        this.lucro = 0.00;
    }

    public void adicionarAoCaixa(Double valor) {
        if (this.caixa == null) {
            this.caixa = 0.00;
        }
        this.caixa += valor;
    }

    public void atualizarValorCaixa(Double valor) {
        this.caixa += valor;
    }
}
