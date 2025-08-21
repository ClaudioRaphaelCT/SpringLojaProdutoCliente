package com.raphael.financeiro.dto.api;

public record MessageResponse<T>(
        String mensagem,
        T dados
) {
}
