package com.raphael.financeiro.dto.cliente;

public record ClienteRequest(
        String nome,
        Double carteira
) {

}
