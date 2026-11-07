package com.example.imobiliaria.dtos;

import com.example.imobiliaria.models.ImovelModel;
import com.example.imobiliaria.models.StatusImovelEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ImovelDto (
    Long id,

    @NotBlank(message = "Endereço is required.")
    @Size(max = 100, message = "Endereço must be at most 100 characters.")
    String endereco,

    @NotBlank(message = "Tipo de imóvel is required.")
    @Size(max = 50, message = "Tipo de imóvel must be at most 50 characters.")
    String tipoImovel,

    @NotNull(message = "Valor is required.")
    @Positive(message = "Valor must be positive.")
    BigDecimal valor,

    @NotNull (message = "Status is required.")
    StatusImovelEnum status,

    @NotNull(message = "Proprietário is required.")
    ClienteDto proprietario
){
    public ImovelModel toModel(){
        ImovelModel imovel = new ImovelModel();

        imovel.setId(this.id);
        imovel.setEndereco(this.endereco);
        imovel.setTipoImovel(this.tipoImovel);
        imovel.setValor(this.valor);
        imovel.setStatus(this.status);

        if(this.proprietario != null){
            imovel.setProprietario(this.proprietario.toModel());
        }
        return imovel;
    }
}
