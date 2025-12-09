package com.Preciffy.precifyapp.Controller;

import com.Preciffy.precifyapp.Dto.Request.PrecificacaoRequestDTO;
import com.Preciffy.precifyapp.Dto.Response.PrecificacaoResponseDTO;
import com.Preciffy.precifyapp.service.PrecificacaoService;
import jakarta.validation.Valid;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/precificacao")
@RequiredArgsConstructor

public class PrecificacaoController {

    @Autowired
    private PrecificacaoService precificacaoService;

    @PostMapping("/calcular")
    public ResponseEntity<PrecificacaoResponseDTO> calcular(@RequestBody @Valid PrecificacaoRequestDTO request) {
        PrecificacaoResponseDTO resultado = precificacaoService.calcular(request);
        return ResponseEntity.ok(resultado);

    }

}
