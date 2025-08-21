package com.raphael.financeiro.dto.produto;

public record ProdutoRequest(
        String nome,
        Integer quantidade,
        Double valor,
        Long lojaId
) {
}
