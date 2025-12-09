package com.Preciffy.precifyapp.Dto.Request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public record CustosManuaisRequestDTO(
        @NotBlank(message = "O custo manual precisa possuir um nome")
        String nome,

        @NotNull(message = "O valor do custo manual não pode ser vazio")
        @DecimalMin(value = "0",inclusive = true, message = " O valor do custo manual precisa ser 0 ou superior")
        BigDecimal valor


){



}
