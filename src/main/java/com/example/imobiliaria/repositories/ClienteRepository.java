package com.example.imobiliaria.repositories;

import com.example.imobiliaria.models.ClienteModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<ClienteModel, Long> {
    boolean existsByName(String name);
    boolean existsByDocumento(String documento);
}
