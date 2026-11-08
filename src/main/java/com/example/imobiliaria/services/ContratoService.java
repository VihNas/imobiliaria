package com.example.imobiliaria.services;

import com.example.imobiliaria.models.ContratoModel;
import com.example.imobiliaria.repositories.ContratoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class ContratoService {

    final ContratoRepository contratoRepository;

    public ContratoService(ContratoRepository contratoRepository) {
        this.contratoRepository = contratoRepository;
    }

    @Transactional
    public ContratoModel save(ContratoModel contratoModel) {
        return contratoRepository.save(contratoModel);
    }

    @Transactional
    public void delete(ContratoModel contratoModel) {
        contratoRepository.delete(contratoModel);
    }

    public Page<ContratoModel> findAll(Pageable pageable) {
        return contratoRepository.findAll(pageable);
    }

    public Optional<ContratoModel> findById(Long id) {
        return contratoRepository.findById(id);
    }
}