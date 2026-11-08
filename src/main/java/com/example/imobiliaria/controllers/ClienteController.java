package com.example.imobiliaria.controllers;


import com.example.imobiliaria.dtos.ClienteDto;
import com.example.imobiliaria.models.ClienteModel;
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
@CrossOrigin(origins= "*", maxAge = 3600)
@RequestMapping("/v1/cliente")
public class ClienteController {
    private final ImobiliariaFacade imobiliariaFacade;
    public ClienteController(ImobiliariaFacade imobiliariaFacade) {
        this.imobiliariaFacade= imobiliariaFacade;
    }

    //Cadastrar cliente
    @PostMapping
    public ResponseEntity<Object> saveCliente(@RequestBody @Valid ClienteDto clienteDto) {
        ClienteModel clienteModel= clienteDto.toModel();
        ClienteModel clienteSalvo= imobiliariaFacade.clienteSave(clienteModel);
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteSalvo);
    }

    //Buscar cliente por id
    @GetMapping("/{id}")
    public ResponseEntity<Object> getClienteById(@PathVariable Long id) {
        var clienteOptional= imobiliariaFacade.clienteFindById(id);
        if (clienteOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente not found");
        }
        return ResponseEntity.status(HttpStatus.OK).body(clienteOptional.get());
    }

    //Listar clientes
    @GetMapping
    public ResponseEntity<Page<ClienteModel>> getAllClientes(@PageableDefault(page = 0, size = 10, sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.status(HttpStatus.OK).body(imobiliariaFacade.clienteFindAll(pageable));
    }

    // Atualizar cliente
    @PutMapping("/{id}")
    public ResponseEntity<Object> updateCliente(@PathVariable Long id, @RequestBody @Valid ClienteDto clienteDto) {
        var clienteOptional = imobiliariaFacade.clienteFindById(id);
        if (clienteOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente not found");
        }

        ClienteModel clienteModel = clienteDto.toModel();
        clienteModel.setId(id);
        ClienteModel clienteAtualizado = imobiliariaFacade.clienteSave(clienteModel);
        return ResponseEntity.status(HttpStatus.OK).body(clienteAtualizado);
    }

    // Deletar cliente
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteCliente(@PathVariable Long id) {
        var clienteOptional= imobiliariaFacade.clienteFindById(id);
        if (clienteOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente not found");
        }
        imobiliariaFacade.clienteDelete(clienteOptional.get());
        return ResponseEntity.status(HttpStatus.OK).body("Cliente deleted successfully");
    }
}
