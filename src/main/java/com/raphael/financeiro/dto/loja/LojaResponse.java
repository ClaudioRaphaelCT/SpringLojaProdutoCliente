package com.raphael.financeiro.dto.loja;

import com.raphael.financeiro.dto.produto.ProdutoResponse;

import java.util.List;

public record LojaResponse(
        Long id,
        String nome,
        Double caixa,
        Double lucro,
        List<ProdutoResponse> produtos
) {
}
