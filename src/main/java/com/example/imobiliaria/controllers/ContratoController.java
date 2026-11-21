package com.example.imobiliaria.controllers;

import com.example.imobiliaria.dtos.ContratoDto;
import com.example.imobiliaria.models.ContratoModel;
import com.example.imobiliaria.services.ImobiliariaFacade;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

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

    // Buscar contrato por ID
    @GetMapping("/{id}")
    public ResponseEntity<Object> getContratoById(@PathVariable Long id) {
        var contratoOptional = imobiliariaFacade.contratoFindById(id);
        if (contratoOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Contrato not found");
        }
        return ResponseEntity.status(HttpStatus.OK).body(contratoOptional.get());
    }

    // Listar contratos
    @GetMapping
    public ResponseEntity<Page<ContratoModel>> getAllContratos(
            @PageableDefault(page = 0, size = 10, sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.status(HttpStatus.OK).body(imobiliariaFacade.contratoFindAll(pageable));
    }

    // Atualizar contrato
    @PutMapping("/{id}")
    public ResponseEntity<Object> updateContrato(
            @PathVariable Long id,
            @RequestBody @Valid ContratoDto contratoDto) {

        ContratoModel contratoModel = contratoDto.toModel();
        ContratoModel contratoAtualizado = imobiliariaFacade.contratoUpdate(id, contratoModel);

        return ResponseEntity.status(HttpStatus.OK).body(contratoAtualizado);
    }

    // Encerrar contrato
    @PutMapping("/{id}/encerrar")
    public ResponseEntity<Object> encerrarContrato(@PathVariable Long id) {
        ContratoModel contratoEncerrado = imobiliariaFacade.contratoEncerrar(id);
        return ResponseEntity.status(HttpStatus.OK).body(contratoEncerrado);
    }

    // Deletar contrato
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteContrato(@PathVariable Long id) {
        imobiliariaFacade.contratoDelete(id);
        return ResponseEntity.status(HttpStatus.OK).body("Contrato deleted successfully");
    }
}
