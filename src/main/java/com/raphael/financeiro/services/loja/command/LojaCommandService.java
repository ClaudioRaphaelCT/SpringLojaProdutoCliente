package com.raphael.financeiro.services.loja.command;

import com.raphael.financeiro.dto.api.MessageResponse;
import com.raphael.financeiro.dto.loja.LojaRequest;
import com.raphael.financeiro.dto.loja.LojaResponse;

public interface LojaCommandService {
    MessageResponse<LojaResponse> inserir(LojaRequest request);

    MessageResponse<LojaResponse> atualizar(Long id, LojaRequest request);

    MessageResponse<Void> apagar(Long id);
}
