package com.example.imobiliaria.controllers;

import com.example.imobiliaria.services.ImobiliariaFacade;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/v1/pagamento")
public class PagamentoController {
    private final ImobiliariaFacade imobiliariaFacade;
    public PagamentoController(ImobiliariaFacade imobiliariaFacade) {
        this.imobiliariaFacade= imobiliariaFacade;
    }

}