
package com.example.imobiliaria.services;

import com.example.imobiliaria.models.ContratoModel;
import com.example.imobiliaria.models.StatusContratoEnum;
import com.example.imobiliaria.repositories.ContratoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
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

    public boolean existsConflitoVigencia(
            Long imovelId,
            StatusContratoEnum status,
            LocalDate dataFim,
            LocalDate dataInicio) {

        return contratoRepository.existsByImovelIdAndStatusAndDataInicioLessThanEqualAndDataFimGreaterThanEqual(
                imovelId, status, dataFim, dataInicio);
    }

    public boolean existsConflitoVigenciaIgnorandoContrato(
            Long imovelId,
            StatusContratoEnum status,
            LocalDate dataFim,
            LocalDate dataInicio,
            Long id) {

        return contratoRepository.existsByImovelIdAndStatusAndDataInicioLessThanEqualAndDataFimGreaterThanEqualAndIdNot(
                imovelId, status, dataFim, dataInicio, id);
    }
}
