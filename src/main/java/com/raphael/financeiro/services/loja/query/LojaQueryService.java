package com.raphael.financeiro.services.loja.query;

import com.raphael.financeiro.dto.api.MessageResponse;
import com.raphael.financeiro.dto.loja.LojaResponse;

import java.util.List;

public interface LojaQueryService {
    MessageResponse<List<LojaResponse>> visualizarTodos();

    MessageResponse<LojaResponse> visualizarId(Long id);

    MessageResponse<LojaResponse> visualizarNome(String nome);
}
