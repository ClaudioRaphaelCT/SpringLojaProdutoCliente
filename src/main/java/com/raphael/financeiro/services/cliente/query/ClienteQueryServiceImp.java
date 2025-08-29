package com.raphael.financeiro.services.cliente.query;

import com.raphael.financeiro.domain.cliente.Cliente;
import com.raphael.financeiro.domain.cliente.ClienteMapper;
import com.raphael.financeiro.domain.cliente.ClienteRepository;
import com.raphael.financeiro.dto.api.MessageResponse;
import com.raphael.financeiro.dto.cliente.ClienteResponse;
import com.raphael.financeiro.utils.MessageService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ClienteQueryServiceImp implements ClienteQueryService {
    private final ClienteRepository repository;
    private final ClienteMapper mapper;
    private final MessageService message;

    @Override
    public MessageResponse<List<ClienteResponse>> visualizarTodos() {
        List<Cliente> clientes = repository.findAll();
        return new MessageResponse<>(
                "cliente.visualizar.todos.sucesso",
                mapper.toDTOList(clientes)
        );
    }
}
