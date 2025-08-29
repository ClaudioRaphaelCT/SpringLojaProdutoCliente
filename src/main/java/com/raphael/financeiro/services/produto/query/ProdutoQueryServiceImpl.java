package com.raphael.financeiro.services.produto.query;

import com.raphael.financeiro.domain.produto.Produto;
import com.raphael.financeiro.domain.produto.ProdutoMapper;
import com.raphael.financeiro.domain.produto.ProdutoRepository;
import com.raphael.financeiro.dto.api.MessageResponse;
import com.raphael.financeiro.dto.produto.ProdutoResponse;
import com.raphael.financeiro.exceptions.NotFoundException;
import com.raphael.financeiro.utils.MessageService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProdutoQueryServiceImpl implements ProdutoQueryService {
    private final ProdutoRepository repository;
    private final ProdutoMapper mapper;
    private final MessageService message;

    @Override
    public MessageResponse<List<ProdutoResponse>> visualizarTodos() {
        List<Produto> produtos = repository.findAll();
        return new MessageResponse<>(message.getMessage("produto.visualizar.todos.sucesso"),
                mapper.toDTOList(produtos));
    }

    @Override
    public MessageResponse<ProdutoResponse> visualizarId(Long id) {
        var produtos = repository.findById(id).orElseThrow(() -> {
            return new NotFoundException(message.getMessage("produto.id.inexistente", id));
        });
        return new MessageResponse<>(
                message.getMessage("produto.visualizar.id", id),
                mapper.toDTO(produtos)
        );
    }
}
