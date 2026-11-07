package com.example.imobiliaria.dtos;

import com.example.imobiliaria.models.ContratoModel;
import com.example.imobiliaria.models.StatusContratoEnum;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ContratoDto (
        Long id,

        @NotNull (message = "Data de início is required.")
        LocalDate dataInicio,

        @NotNull (message = "Data de fim is required.")
        LocalDate dataFim,

        @NotNull(message = "Valor is required.")
        @Positive(message = "Valor must be positive." )
        BigDecimal valor,

        @NotNull(message = "Status is required.")
        StatusContratoEnum status,

        @NotNull(message = "Inquilino is required.")
        ClienteDto inquilino,

        @NotNull(message = "Imóvel is required.")
        ImovelDto imovel
){
    public ContratoModel toModel(){
        ContratoModel contrato = new ContratoModel();

        contrato.setId(this.id);
        contrato.setDataInicio(this.dataInicio);
        contrato.setDataFim(this.dataFim);
        contrato.setValor(this.valor);
        contrato.setStatus(this.status);

        if(this.inquilino != null){
            contrato.setInquilino(this.inquilino.toModel());
        }
        if(this.imovel != null){
            contrato.setImovel(this.imovel.toModel());
        }
        return contrato;
    }
}
