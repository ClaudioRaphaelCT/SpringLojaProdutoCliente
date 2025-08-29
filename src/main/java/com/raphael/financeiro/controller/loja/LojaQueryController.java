package com.raphael.financeiro.controller.loja;

import com.raphael.financeiro.dto.api.MessageResponse;
import com.raphael.financeiro.dto.loja.LojaResponse;
import com.raphael.financeiro.services.loja.query.LojaQueryService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("v1/lojas")
@AllArgsConstructor
public class LojaQueryController {
    private final LojaQueryService service;

    @GetMapping
    public ResponseEntity<MessageResponse<List<LojaResponse>>> visualizarTodos() {
        return ResponseEntity.ok().body(service.visualizarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MessageResponse<LojaResponse>> visualizarId(@PathVariable("id") Long id) {
        return ResponseEntity.ok().body(service.visualizarId(id));
    }

    @GetMapping("/buscar")
    public ResponseEntity<MessageResponse<LojaResponse>> visualizarNome(@RequestParam("nome") String nome) {
        return ResponseEntity.ok().body(service.visualizarNome(nome));
    }
}
