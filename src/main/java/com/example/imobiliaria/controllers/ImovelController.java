package com.example.imobiliaria.controllers;

import com.example.imobiliaria.dtos.ImovelDto;
import com.example.imobiliaria.models.ImovelModel;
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

    // Buscar imóvel por id
    @GetMapping("/{id}")
    public ResponseEntity<Object> getImovelById(@PathVariable Long id) {
        var imovelOptional= imobiliariaFacade.imovelFindById(id);
        if (imovelOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Imóvel not found");
        }
        return ResponseEntity.status(HttpStatus.OK).body(imovelOptional.get());
    }

    // Listar imóveis
    @GetMapping
    public ResponseEntity<Page<ImovelModel>> getAllImoveis(
            @PageableDefault(page =0, size=10, sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.status(HttpStatus.OK).body(imobiliariaFacade.imovelFindAll(pageable));
    }

    // Atualizar imovel
    @PutMapping("/{id}")
    public ResponseEntity<Object> updateImovel(@PathVariable Long id, @RequestBody @Valid ImovelDto imovelDto) {
        var imovelOptional = imobiliariaFacade.imovelFindById(id);
        if (imovelOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Imóvel not found");
        }

        ImovelModel imovelModel= imovelDto.toModel();
        imovelModel.setId(id);
        ImovelModel imovelAtualizado = imobiliariaFacade.imovelSave(imovelModel);

        return ResponseEntity.status(HttpStatus.OK).body(imovelAtualizado);
    }

    // Deletar imóvel
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteImovel(@PathVariable Long id) {
        var imovelOptional= imobiliariaFacade.imovelFindById(id);
        if (imovelOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Imóvel not found");
        }
        imobiliariaFacade.imovelDelete(imovelOptional.get());
        return ResponseEntity.status(HttpStatus.OK).body("Imóvel deleted successfully");
    }
}