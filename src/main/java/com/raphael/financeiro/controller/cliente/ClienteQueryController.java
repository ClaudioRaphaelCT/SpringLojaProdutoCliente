package com.raphael.financeiro.controller.cliente;

import com.raphael.financeiro.dto.api.MessageResponse;
import com.raphael.financeiro.dto.cliente.ClienteResponse;
import com.raphael.financeiro.services.cliente.query.ClienteQueryService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("v1/clientes")
@AllArgsConstructor
public class ClienteQueryController {
    private final ClienteQueryService service;

    @GetMapping
    public ResponseEntity<MessageResponse<List<ClienteResponse>>> visualizarTodos() {
        return ResponseEntity.ok().body(service.visualizarTodos());
    }
}
