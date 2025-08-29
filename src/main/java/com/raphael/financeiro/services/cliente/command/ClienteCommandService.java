package com.raphael.financeiro.services.cliente.command;

import com.raphael.financeiro.dto.api.MessageResponse;
import com.raphael.financeiro.dto.cliente.ClienteRequest;
import com.raphael.financeiro.dto.cliente.ClienteResponse;
import com.raphael.financeiro.dto.cliente.ClienteValorDTO;

public interface ClienteCommandService {
    MessageResponse<ClienteResponse> inserir(ClienteRequest request);

    MessageResponse<ClienteResponse> atualizar(Long id, ClienteRequest request);

    MessageResponse<Void> apagar(Long id);

    MessageResponse<Void> inserirValorCarteira(Long id, ClienteValorDTO dto);

}
