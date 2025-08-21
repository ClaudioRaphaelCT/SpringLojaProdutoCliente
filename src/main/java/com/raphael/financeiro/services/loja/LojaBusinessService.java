package com.raphael.financeiro.services.loja;

import com.raphael.financeiro.domain.loja.LojaMapper;
import com.raphael.financeiro.domain.loja.LojaRepository;
import com.raphael.financeiro.dto.api.MessageResponse;
import com.raphael.financeiro.dto.loja.LojaRequest;
import com.raphael.financeiro.dto.loja.LojaResponse;
import com.raphael.financeiro.exceptions.NotFoundException;
import com.raphael.financeiro.utils.MessageService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class LojaBusinessService {
    private final LojaRepository repository;
    private final LojaMapper mapper;
    private final MessageService message;

    @Transactional
    public MessageResponse<LojaResponse> inserir(LojaRequest request) {
        var loja = mapper.toEntity(request);
        loja = repository.save(loja);
        return new MessageResponse<>(message.getMessage("loja.inserir.sucesso"), mapper.toDTO(loja));
    }

    @Transactional
    public MessageResponse<LojaResponse> atualizar(Long id, LojaRequest request) {
        var loja = repository.findById(id).orElseThrow(() ->
                new NotFoundException(message.getMessage("loja.id.inexistente", id)));
        var lojaAtualizada = mapper.updateFromRequest(request, loja);
        lojaAtualizada = repository.save(lojaAtualizada);
        return new MessageResponse<>(
                message.getMessage("loja.id.atualizar.sucesso", id),
                mapper.toDTO(lojaAtualizada));
    }

    @Transactional
    public MessageResponse<Void> apagar(Long id) {
        if (!repository.existsById(id)) {
            throw new NotFoundException(message.getMessage("loja.id.inexistente", id));
        }
        repository.deleteById(id);
        return new MessageResponse<>(
                message.getMessage("loja.id.apagar.sucesso"),
                null
        );
    }
}
