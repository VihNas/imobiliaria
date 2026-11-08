package com.example.imobiliaria.services;

import com.example.imobiliaria.exceptions.AlreadyExistsException;
import com.example.imobiliaria.models.ClienteModel;
import com.example.imobiliaria.repositories.ClienteRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
@Service
public class ClienteService {
    final ClienteRepository clienteRepository;
    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Transactional
    public ClienteModel save(ClienteModel clienteModel) {
        if (clienteModel.getId() == null && clienteRepository.existsByDocumento(clienteModel.getDocumento())) {
            throw new AlreadyExistsException("Cliente já cadastrado com este documento.");
        }
        return clienteRepository.save(clienteModel);
    }

    @Transactional
    public void delete(ClienteModel clienteModel) {
        clienteRepository.delete(clienteModel);
    }
    public Page<ClienteModel> findAll(Pageable pageable) {
        return clienteRepository.findAll(pageable);
    }
    public Optional<ClienteModel> findById(Long id) {
        return clienteRepository.findById(id);
    }
}
