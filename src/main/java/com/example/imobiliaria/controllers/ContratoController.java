package com.example.imobiliaria.controllers;

import com.example.imobiliaria.dtos.ContratoDto;
import com.example.imobiliaria.models.ContratoModel;
import com.example.imobiliaria.services.ImobiliariaFacade;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/v1/contrato")
public class ContratoController {
    private final ImobiliariaFacade imobiliariaFacade;
    public ContratoController(ImobiliariaFacade imobiliariaFacade) {
        this.imobiliariaFacade = imobiliariaFacade;
    }

    // Cadastrar contrato
    @PostMapping
    public ResponseEntity<Object> saveContrato(@RequestBody @Valid ContratoDto contratoDto) {
        ContratoModel contratoModel= contratoDto.toModel();
        ContratoModel contratoSalvo = imobiliariaFacade.contratoSave(contratoModel);

        return ResponseEntity.status(HttpStatus.CREATED).body(contratoSalvo);
    }
}
