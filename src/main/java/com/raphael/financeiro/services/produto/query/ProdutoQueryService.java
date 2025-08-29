package com.raphael.financeiro.services.produto.query;

import com.raphael.financeiro.dto.api.MessageResponse;
import com.raphael.financeiro.dto.produto.ProdutoResponse;

import java.util.List;

public interface ProdutoQueryService {
    MessageResponse<List<ProdutoResponse>> visualizarTodos();

    MessageResponse<ProdutoResponse> visualizarId(Long id);

}
