package com.raphael.financeiro.services.loja.command;

import com.raphael.financeiro.domain.loja.LojaMapper;
import com.raphael.financeiro.domain.loja.LojaRepository;
import com.raphael.financeiro.dto.api.MessageResponse;
import com.raphael.financeiro.dto.loja.LojaRequest;
import com.raphael.financeiro.dto.loja.LojaResponse;
import com.raphael.financeiro.exceptions.NotFoundException;
import com.raphael.financeiro.utils.MessageService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@Slf4j
public class LojaCommandServiceImpl implements LojaCommandService {
    private final LojaRepository repository;
    private final LojaMapper mapper;
    private final MessageService message;

    @Transactional
    @Override
    public MessageResponse<LojaResponse> inserir(LojaRequest request) {
        log.info("Iniciando a execução...  #INSERIR");
        var loja = mapper.toEntity(request);
        loja.inicializarParaNovoRegistro();
        loja = repository.save(loja);
        log.info("Loja salva com sucesso {}", loja);
        return new MessageResponse<>(message.getMessage("loja.inserir.sucesso"), mapper.toDTO(loja));
    }

    @Transactional
    @Override
    public MessageResponse<LojaResponse> atualizar(Long id, LojaRequest request) {
        log.info("Inicio a execução...  #Atualizar");
        var loja = repository.findById(id).orElseThrow(() -> {
            log.error("Erro ao atualizar loja: ID {} não encontrado. ", id);
            return new NotFoundException(message.getMessage("loja.id.inexistente", id));
        });
        if (request.caixa() != null) {
            loja.setCaixa(request.caixa());
        }
        var lojaAtualizada = mapper.updateFromRequest(request, loja);
        lojaAtualizada = repository.save(lojaAtualizada);
        log.info("Loja atualizada com sucesso: DE: {} {} , PARA: {} {}",
                loja.getNome(), loja.getCaixa(), lojaAtualizada.getNome(), lojaAtualizada.getCaixa());
        return new MessageResponse<>(
                message.getMessage("loja.id.atualizar.sucesso", id),
                mapper.toDTO(lojaAtualizada));
    }

    @Transactional
    @Override
    public MessageResponse<Void> apagar(Long id) {
        log.info("Inicio a execução...  #Apagar");
        if (!repository.existsById(id)) {
            log.error("Erro ao apagar loja: ID {} não encontrado.", id);
            throw new NotFoundException(message.getMessage("loja.id.inexistente", id));
        }
        repository.deleteById(id);
        log.info("Loja apagada com sucesso, ID {}", id);
        return new MessageResponse<>(
                message.getMessage("loja.id.apagar.sucesso", id),
                null
        );
    }
}
