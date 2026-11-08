package com.example.imobiliaria.controllers;


import com.example.imobiliaria.dtos.ClienteDto;
import com.example.imobiliaria.models.ClienteModel;
import com.example.imobiliaria.services.ImobiliariaFacade;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins= "*", maxAge = 3600)
@RequestMapping("/v1/cliente")
public class ClienteController {
    private final ImobiliariaFacade imobiliariaFacade;
    public ClienteController(ImobiliariaFacade imobiliariaFacade) {
        this.imobiliariaFacade= imobiliariaFacade;
    }

    @PostMapping
    public ResponseEntity<Object> saveCliente(@RequestBody @Valid ClienteDto clienteDto) {
        ClienteModel clienteModel= clienteDto.toModel();
        ClienteModel clienteSalvo= imobiliariaFacade.clienteSave(clienteModel);
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteSalvo);
    }
}
