package com.raphael.financeiro.controller.loja;

import com.raphael.financeiro.dto.api.MessageResponse;
import com.raphael.financeiro.dto.loja.LojaRequest;
import com.raphael.financeiro.dto.loja.LojaResponse;
import com.raphael.financeiro.services.loja.command.LojaCommandService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("v1/lojas")
@AllArgsConstructor
public class LojaCommandController {
    private final LojaCommandService service;

    @PostMapping
    public ResponseEntity<MessageResponse<LojaResponse>> inserir(@RequestBody LojaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.inserir(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MessageResponse<LojaResponse>> atualizar(@PathVariable("id") Long id,
                                                                   @RequestBody LojaRequest request
    ) {
        return ResponseEntity.ok().body(service.atualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<MessageResponse<Void>> apagar(@PathVariable("id") Long id) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(service.apagar(id));
    }

}
