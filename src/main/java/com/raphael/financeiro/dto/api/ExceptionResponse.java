package com.raphael.financeiro.dto.api;

import java.util.Map;

public record ExceptionResponse(
        String mensagem,
        Map<String, String> erros
) {
}
