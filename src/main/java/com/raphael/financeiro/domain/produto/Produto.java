package com.raphael.financeiro.domain.produto;

import com.raphael.financeiro.domain.loja.Loja;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "produtos")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private Integer quantidade;
    private Double valor;
    @JoinColumn(name = "loja_id")
    @ManyToOne(fetch = FetchType.LAZY)
    private Loja loja;

    public Double diferencaValor(Double novoValor) {
        if (this.valor == null) {
            this.valor = novoValor;
        }
        return novoValor - this.valor;
    }

}
