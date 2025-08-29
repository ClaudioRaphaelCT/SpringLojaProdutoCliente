package com.raphael.financeiro.services.produto.command;

import com.raphael.financeiro.dto.api.MessageResponse;
import com.raphael.financeiro.dto.produto.ProdutoRequest;
import com.raphael.financeiro.dto.produto.ProdutoResponse;

public interface ProdutoCommandService {
    MessageResponse<ProdutoResponse> inserir(ProdutoRequest request);

    MessageResponse<ProdutoResponse> atualizar(Long id, ProdutoRequest request);

    MessageResponse<ProdutoResponse> apagar(Long id);
}
