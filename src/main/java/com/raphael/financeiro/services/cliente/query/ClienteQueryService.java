package com.raphael.financeiro.services.cliente.query;

import com.raphael.financeiro.dto.api.MessageResponse;
import com.raphael.financeiro.dto.cliente.ClienteResponse;

import java.util.List;

public interface ClienteQueryService {

    MessageResponse<List<ClienteResponse>> visualizarTodos();
}
