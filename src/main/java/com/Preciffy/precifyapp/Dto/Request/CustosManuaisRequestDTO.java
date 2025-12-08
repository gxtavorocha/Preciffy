package com.Preciffy.precifyapp.Dto.Request;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public record CustosManuaisRequestDTO(
        String nome,
        BigDecimal valor,
        List<CustosManuaisRequestDTO> custosManuais
){



}
