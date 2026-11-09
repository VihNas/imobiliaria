package com.example.imobiliaria.controllers;

import com.example.imobiliaria.dtos.PagamentoDto;
import com.example.imobiliaria.models.PagamentoModel;
import com.example.imobiliaria.services.ImobiliariaFacade;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/v1/pagamento")
public class PagamentoController {

    private final ImobiliariaFacade imobiliariaFacade;
    public PagamentoController(ImobiliariaFacade imobiliariaFacade) {
        this.imobiliariaFacade = imobiliariaFacade;
    }

    // Cadastrar pagamento
    @PostMapping
    public ResponseEntity<Object> savePagamento(@RequestBody @Valid PagamentoDto pagamentoDto) {
        PagamentoModel pagamentoModel = pagamentoDto.toModel();
        PagamentoModel pagamentoSalvo = imobiliariaFacade.pagamentoSave(pagamentoModel);

        return ResponseEntity.status(HttpStatus.CREATED).body(pagamentoSalvo);
    }

    // Buscar pagamento por id
    @GetMapping("/{id}")
    public ResponseEntity<Object> getPagamentoById(@PathVariable Long id) {
        var pagamento= imobiliariaFacade.pagamentoFindById(id);
        if (pagamento.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Pagamento não encontrado.");
        }
        return ResponseEntity.status(HttpStatus.OK).body(pagamento.get());
    }

    // Listar pagamentos
    @GetMapping
    public ResponseEntity<Object> getAllPagamentos(
            @PageableDefault(page = 0, size= 10, sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
        var pagamentos = imobiliariaFacade.pagamentoFindAll(pageable);
        return ResponseEntity.status(HttpStatus.OK).body(pagamentos);
    }

    // Registrar o pagamento
    @PutMapping("/{id}/registrar")
    public ResponseEntity<Object> registrarPagamento(@PathVariable Long id) {
        PagamentoModel pagamento = imobiliariaFacade.pagamentoRegistrar(id);
        return ResponseEntity.status(HttpStatus.OK).body(pagamento);
    }

    // Deletar pagamento
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deletePagamento(@PathVariable Long id) {
        imobiliariaFacade.pagamentoDelete(id);
        return ResponseEntity.status(HttpStatus.OK).body("Pagamento deleted successfully");
    }

    // Atualizar pagamento
    @PutMapping("/{id}")
    public ResponseEntity<Object> updatePagamento(@PathVariable Long id, @RequestBody @Valid PagamentoDto pagamentoDto) {
        PagamentoModel pagamentoModel = pagamentoDto.toModel();
        PagamentoModel pagamentoAtualizado =imobiliariaFacade.pagamentoUpdate(id, pagamentoModel);
        return ResponseEntity.status(HttpStatus.OK).body(pagamentoAtualizado);
    }
}