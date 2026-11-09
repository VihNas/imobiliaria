package com.example.imobiliaria.controllers;

import com.example.imobiliaria.dtos.PagamentoDto;
import com.example.imobiliaria.models.PagamentoModel;
import com.example.imobiliaria.services.ImobiliariaFacade;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/v1/pagamento")
public class PagamentoController {
    private final ImobiliariaFacade imobiliariaFacade;
    public PagamentoController(ImobiliariaFacade imobiliariaFacade) {
        this.imobiliariaFacade= imobiliariaFacade;
    }

    // Cadastrar pagamento
    @PostMapping
    public ResponseEntity<Object> savePagamento(@RequestBody @Valid PagamentoDto pagamentoDto) {
        PagamentoModel pagamentoModel = pagamentoDto.toModel();
        PagamentoModel pagamentoSalvo = imobiliariaFacade.pagamentoSave(pagamentoModel);

        return ResponseEntity.status(HttpStatus.CREATED).body(pagamentoSalvo);
    }
}