package com.example.imobiliaria.services;

import com.example.imobiliaria.exceptions.AlreadyExistsException;
import com.example.imobiliaria.models.ImovelModel;
import com.example.imobiliaria.repositories.ImovelRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ImovelService {

    final ImovelRepository imovelRepository;

    public ImovelService(ImovelRepository imovelRepository) {
        this.imovelRepository = imovelRepository;
    }

    @Transactional
    public ImovelModel save(ImovelModel imovelModel) {
        if (imovelModel.getId() == null && imovelRepository.existsByEndereco(imovelModel.getEndereco())) {
            throw new AlreadyExistsException("Já existe um imóvel cadastrado neste endereço");
        }

        return imovelRepository.save(imovelModel);
    }

    @Transactional
    public void delete(ImovelModel imovelModel) {
        imovelRepository.delete(imovelModel);
    }

    public Page<ImovelModel> findAll(Pageable pageable) {
        return imovelRepository.findAll(pageable);
    }

    public Optional<ImovelModel> findById(Long id) {
        return imovelRepository.findById(id);
    }
}