package com.raphael.financeiro.dto.produto;

public record ProdutoResponse(
        Long id,
        String nome,
        Integer quantidade,
        Double valor
) {
}
