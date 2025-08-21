package com.raphael.financeiro.controller.cliente;

import com.raphael.financeiro.dto.api.MessageResponse;
import com.raphael.financeiro.dto.cliente.ClienteRequest;
import com.raphael.financeiro.dto.cliente.ClienteResponse;
import com.raphael.financeiro.dto.cliente.ClienteValorDTO;
import com.raphael.financeiro.services.cliente.ClienteBusinessService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("v1/clientes")
@AllArgsConstructor
public class ClienteBusinessController {
    private final ClienteBusinessService service;

    @PostMapping
    public ResponseEntity<MessageResponse<ClienteResponse>> inserir(@RequestBody ClienteRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.inserir(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MessageResponse<ClienteResponse>> atualizar(
            @PathVariable("id") Long id, @RequestBody ClienteRequest request) {
        return ResponseEntity.ok().body(service.atualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<MessageResponse<ClienteResponse>> apagar(@PathVariable("id") Long id) {
        return ResponseEntity.ok().body(service.apagar(id));
    }

    @PostMapping("/carteira/{id}")
    public ResponseEntity<MessageResponse<ClienteResponse>> adicionarValorCarteira(
            @PathVariable("id") Long id, @RequestBody ClienteValorDTO request
    ) {
        return ResponseEntity.ok().body(service.inserirValorCarteira(id, request));
    }
}
