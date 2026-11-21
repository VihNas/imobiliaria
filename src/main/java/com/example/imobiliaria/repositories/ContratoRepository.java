
package com.example.imobiliaria.repositories;

import com.example.imobiliaria.models.ContratoModel;
import com.example.imobiliaria.models.StatusContratoEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface ContratoRepository extends JpaRepository<ContratoModel, Long> {

    boolean existsByImovelIdAndStatusAndDataInicioLessThanEqualAndDataFimGreaterThanEqual(
            Long imovelId,
            StatusContratoEnum status,
            LocalDate novaDataFim,
            LocalDate novaDataInicio
    );

    boolean existsByImovelIdAndStatusAndDataInicioLessThanEqualAndDataFimGreaterThanEqualAndIdNot(
            Long imovelId,
            StatusContratoEnum status,
            LocalDate novaDataFim,
            LocalDate novaDataInicio,
            Long id
    );
}
