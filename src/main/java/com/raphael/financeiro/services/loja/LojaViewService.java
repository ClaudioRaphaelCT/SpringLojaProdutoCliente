package com.raphael.financeiro.services.loja;

import com.raphael.financeiro.domain.loja.Loja;
import com.raphael.financeiro.domain.loja.LojaMapper;
import com.raphael.financeiro.domain.loja.LojaRepository;
import com.raphael.financeiro.dto.api.MessageResponse;
import com.raphael.financeiro.dto.loja.LojaResponse;
import com.raphael.financeiro.exceptions.NotFoundException;
import com.raphael.financeiro.exceptions.RecursoNaoEncontradoException;
import com.raphael.financeiro.utils.MessageService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class LojaViewService {
    private final LojaRepository repository;
    private final LojaMapper mapper;
    private final MessageService message;


    public MessageResponse<List<LojaResponse>> visualizarTodos() {
        List<Loja> lojas = repository.findAll();
        return new MessageResponse<>(
                message.getMessage("loja.visualizar.todos.sucesso"),
                mapper.toDTOList(lojas)
        );
    }

    public MessageResponse<LojaResponse> visualizarId(Long id) {
        var loja = repository.findById(id).orElseThrow(() ->
                new NotFoundException(message.getMessage("loja.id.inexistente", id)));
        return new MessageResponse<>(
                message.getMessage("loja.visualizar.id", id),
                mapper.toDTO(loja)
        );
    }

    public MessageResponse<LojaResponse> visualizarNome(String nome) {
        var loja = repository.findByNome(nome);
        if (loja == null) {
            throw new RecursoNaoEncontradoException(
                    message.getMessage("loja.nome.inexistente", nome.toUpperCase()));
        }
        return new MessageResponse<>(
                message.getMessage("loja.visualizar.nome", nome.toUpperCase()),
                mapper.toDTO(loja)
        );
    }
}
