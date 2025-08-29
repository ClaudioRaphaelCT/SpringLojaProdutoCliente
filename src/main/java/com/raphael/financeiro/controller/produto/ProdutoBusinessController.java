package com.raphael.financeiro.controller.produto;

import com.raphael.financeiro.dto.api.MessageResponse;
import com.raphael.financeiro.dto.produto.ProdutoRequest;
import com.raphael.financeiro.dto.produto.ProdutoResponse;
import com.raphael.financeiro.services.produto.command.ProdutoCommandService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("v1/produtos")
@AllArgsConstructor
public class ProdutoBusinessController {
    private final ProdutoCommandService service;

    @PostMapping
    public ResponseEntity<MessageResponse<ProdutoResponse>> inserir(@RequestBody ProdutoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.inserir(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MessageResponse<ProdutoResponse>> atualizar(
            @PathVariable("id") Long id, @RequestBody ProdutoRequest request) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(service.atualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<MessageResponse<ProdutoResponse>> apagar(@PathVariable("id") Long id) {
        return ResponseEntity.ok().body(service.apagar(id));
    }
}
