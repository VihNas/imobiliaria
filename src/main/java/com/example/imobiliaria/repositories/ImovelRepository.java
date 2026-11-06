package com.example.imobiliaria.repositories;

import com.example.imobiliaria.models.ImovelModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ImovelRepository extends JpaRepository<ImovelModel, Long> {
    boolean existsByEndereco(String endereco);
}
