package com.example.imobiliaria.dtos;

import com.example.imobiliaria.models.ClienteModel;
import com.example.imobiliaria.models.TipoPessoaEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ClienteDto(

        Long id,

        @NotBlank(message = "Name is required.")
        @Size(max = 100, message = "Name must be at most 100 characters.")
        String name,

        @NotBlank(message = "Documento is required.")
        @Size(max = 18, message = "Documento must be at most 18 characters.")
        String documento,

        @NotNull(message = "Tipo de pessoa is required.")
        TipoPessoaEnum tipoPessoa,

        @NotBlank(message = "Endereço is required.")
        @Size(max = 100, message = "Endereço must be at most 100 characters.")
        String endereco,

        @NotBlank(message = "Telefone is required.")
        @Size(max = 15, message = "Telefone must be at mosst 15 characters.")
        String telefone

) {

    public ClienteModel toModel() {

        ClienteModel cliente = new ClienteModel();

        cliente.setId(this.id);
        cliente.setName(this.name);
        cliente.setDocumento(this.documento);
        cliente.setTipoPessoa(this.tipoPessoa);
        cliente.setEndereco(this.endereco);
        cliente.setTelefone(this.telefone);

        return cliente;
    }
}