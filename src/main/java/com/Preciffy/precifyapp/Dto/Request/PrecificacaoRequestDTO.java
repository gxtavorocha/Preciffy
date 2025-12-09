package com.Preciffy.precifyapp.Dto.Request;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

public record PrecificacaoRequestDTO(

    @Valid
    ProdutoRequestDTO produto,


    CustosFixosRequestDTO custosFixos,

    @Valid
    @NotEmpty
    List<CustosManuaisRequestDTO> custosManuais,

    @NotNull(message = " A margem de lucro desejada , não pode ser 0 ou vazia")
    BigDecimal margemDesejada
){}
