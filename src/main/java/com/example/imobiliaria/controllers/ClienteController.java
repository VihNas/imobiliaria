package com.example.imobiliaria.controllers;


import com.example.imobiliaria.services.ImobiliariaFacade;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins= "*", maxAge = 3600)
@RequestMapping("/v1/cliente")
public class ClienteController {
    private final ImobiliariaFacade imobiliariaFacade;
    public ClienteController(ImobiliariaFacade imobiliariaFacade) {
        this.imobiliariaFacade= imobiliariaFacade;
    }
}
