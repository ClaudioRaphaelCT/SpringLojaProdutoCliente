package com.raphael.financeiro.services.produto.command;

import com.raphael.financeiro.domain.loja.LojaRepository;
import com.raphael.financeiro.domain.produto.ProdutoMapper;
import com.raphael.financeiro.domain.produto.ProdutoRepository;
import com.raphael.financeiro.dto.api.MessageResponse;
import com.raphael.financeiro.dto.produto.ProdutoRequest;
import com.raphael.financeiro.dto.produto.ProdutoResponse;
import com.raphael.financeiro.exceptions.NotFoundException;
import com.raphael.financeiro.utils.MessageService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ProdutoCommandServiceImpl implements ProdutoCommandService {
    private final ProdutoRepository repository;
    private final LojaRepository lojaRepository;
    private final ProdutoMapper mapper;
    private final MessageService message;

    @Override
    @Transactional
    public MessageResponse<ProdutoResponse> inserir(ProdutoRequest request) {
        var loja = lojaRepository.findById(request.lojaId()).orElseThrow(() -> {
            return new NotFoundException(message.getMessage("loja.id.inexistente", request.lojaId()));
        });
        var produto = mapper.toEntity(request);
        produto.setLoja(loja);
        produto = repository.save(produto);
        return new MessageResponse<>(
                message.getMessage("produto.inserir.sucesso",
                        request.nome().toUpperCase()),
                mapper.toDTO(produto));
    }

    @Override
    @Transactional
    public MessageResponse<ProdutoResponse> atualizar(Long id, ProdutoRequest request) {
        var produto = repository.findById(id).orElseThrow(() -> {
            return new NotFoundException(message.getMessage("produto.id.inexistente", id));
        });
        Double valorAntigo = produto.getValor();
        var produtoAtualizado = mapper.updateFromRequest(request, produto);
        var loja = lojaRepository.findById(produto.getLoja().getId()).orElseThrow(() -> {
            return new NotFoundException(message.getMessage("loja.id.inexistente", produto.getLoja().getId()));
        });
        Double diferencaValor = produto.diferencaValor(request.valor());
        produtoAtualizado = repository.save(produtoAtualizado);
        return new MessageResponse<>(
                message.getMessage("produto.atualizar.sucesso", id),
                mapper.toDTO(produtoAtualizado)
        );
    }

    @Override
    @Transactional
    public MessageResponse<ProdutoResponse> apagar(Long id) {
        if (!repository.existsById(id)) {
            throw new NotFoundException(message.getMessage("produto.id.inexistente", id));
        }
        repository.deleteById(id);
        return new MessageResponse<>(
                message.getMessage("produto.apagar.sucesso", id),
                null
        );
    }
}
