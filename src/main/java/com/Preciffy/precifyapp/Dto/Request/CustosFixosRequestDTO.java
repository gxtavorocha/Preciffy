package com.Preciffy.precifyapp.Dto.Request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.Map;

public record CustosFixosRequestDTO(


        Map<String,BigDecimal> valoresDosCustosFixos

){}
