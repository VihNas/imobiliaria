package com.example.imobiliaria.controllers;

import com.example.imobiliaria.dtos.ImovelDto;
import com.example.imobiliaria.models.ImovelModel;
import com.example.imobiliaria.services.ImobiliariaFacade;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/v1/imovel")
public class ImovelController {
    private final ImobiliariaFacade imobiliariaFacade;
    public ImovelController(ImobiliariaFacade imobiliariaFacade) {
        this.imobiliariaFacade= imobiliariaFacade;
    }

    // Cadastrar imóvel
    @PostMapping
    public ResponseEntity<Object> saveImovel(@RequestBody @Valid ImovelDto imovelDto) {
        ImovelModel imovelModel = imovelDto.toModel();
        ImovelModel imovelSalvo= imobiliariaFacade.imovelSave(imovelModel);
        return ResponseEntity.status(HttpStatus.CREATED).body(imovelSalvo);
    }
}