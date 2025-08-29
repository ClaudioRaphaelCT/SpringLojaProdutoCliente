package com.raphael.financeiro.dto.loja;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record LojaRequest(
        @NotBlank(message = "loja.nome.vazio")
        String nome,
        @NotNull(message = "loja.caixa.nul")
        Double caixa
) {
}
