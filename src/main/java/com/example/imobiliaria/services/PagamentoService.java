package com.example.imobiliaria.services;

import com.example.imobiliaria.models.PagamentoModel;
import com.example.imobiliaria.repositories.PagamentoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class PagamentoService {

    final PagamentoRepository pagamentoRepository;

    public PagamentoService(PagamentoRepository pagamentoRepository) {
        this.pagamentoRepository = pagamentoRepository;
    }

    @Transactional
    public PagamentoModel save(PagamentoModel pagamentoModel) {
        return pagamentoRepository.save(pagamentoModel);
    }

    @Transactional
    public void delete(PagamentoModel pagamentoModel) {
        pagamentoRepository.delete(pagamentoModel);
    }

    public Page<PagamentoModel> findAll(Pageable pageable) {
        return pagamentoRepository.findAll(pageable);
    }

    public Optional<PagamentoModel> findById(Long id) {
        return pagamentoRepository.findById(id);
    }
}