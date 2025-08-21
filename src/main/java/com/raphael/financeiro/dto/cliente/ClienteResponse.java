package com.raphael.financeiro.dto.cliente;

public record ClienteResponse(
        Long id,
        String nome,
        Double carteira
) {

}
