package com.Preciffy.precifyapp.Dto.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record ProdutoRequestDTO(
        @NotBlank(message = "O produto precisa possuir um nome")
        String nome,

        @NotBlank(message = "O produto precisa possuir uma categoria")
        String categoria,

        @NotNull(message = "O preço de custo não pode ser nulo")
        BigDecimal precoDeCusto

){}
