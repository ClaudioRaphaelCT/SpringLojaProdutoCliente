package com.raphael.financeiro.services.cliente;

import com.raphael.financeiro.domain.cliente.ClienteMapper;
import com.raphael.financeiro.domain.cliente.ClienteRepository;
import com.raphael.financeiro.dto.api.MessageResponse;
import com.raphael.financeiro.dto.cliente.ClienteRequest;
import com.raphael.financeiro.dto.cliente.ClienteResponse;
import com.raphael.financeiro.dto.cliente.ClienteValorDTO;
import com.raphael.financeiro.exceptions.NotFoundException;
import com.raphael.financeiro.utils.MessageService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ClienteBusinessService {
    private final ClienteRepository repository;
    private final ClienteMapper mapper;
    private final MessageService message;

    @Transactional
    public MessageResponse<ClienteResponse> inserir(ClienteRequest request) {
        var cliente = mapper.toEntity(request);
        cliente = repository.save(cliente);
        return new MessageResponse<>(
                message.getMessage("cliente.inserir.sucesso", request.nome().toUpperCase()),
                mapper.toDTO(cliente)
        );
    }

    @Transactional
    public MessageResponse<ClienteResponse> atualizar(Long id, ClienteRequest request) {
        var cliente = repository.findById(id).orElseThrow(() -> {
            return new NotFoundException(message.getMessage("cliente.id.inexistente", id));
        });
        var clienteAtualizado = mapper.updateFromRequest(request, cliente);
        clienteAtualizado = repository.save(clienteAtualizado);
        return new MessageResponse<>(
                message.getMessage("cliente.atualizar.sucesso", id),
                mapper.toDTO(clienteAtualizado)
        );

    }

    @Transactional
    public MessageResponse<ClienteResponse> apagar(Long id) {
        if (!repository.existsById(id)) {
            throw new NotFoundException(message.getMessage("cliente.id.inexistente", id));
        }
        repository.deleteById(id);
        return new MessageResponse<>(
                message.getMessage("cliente.apagar.sucesso", id),
                null
        );
    }

    @Transactional
    public MessageResponse<ClienteResponse> inserirValorCarteira(Long id, ClienteValorDTO request) {
        var cliente = repository.findById(id).orElseThrow(() -> {
            return new NotFoundException(message.getMessage("cliente.id.inexistente", id));
        });
        cliente.setValorCarteira(request.valor());
        return new MessageResponse<>(
                message.getMessage("cliente.valor.inserir", request.valor(), cliente.getNome()),
                null
        );
    }
}
