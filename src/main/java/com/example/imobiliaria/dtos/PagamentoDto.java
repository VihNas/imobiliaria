package com.example.imobiliaria.dtos;

import com.example.imobiliaria.models.PagamentoModel;
import com.example.imobiliaria.models.StatusPagamentoEnum;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PagamentoDto(

        Long id,

        @NotNull(message = "Data de vencimento is required.")
        LocalDate dataVencimento,

        LocalDate dataPagamento,

        @NotNull(message = "Valor is required.")
        @Positive(message = "Valor must be positive.")
        BigDecimal valor,

        @NotNull(message = "Multa is required.")
        @PositiveOrZero(message = "Multa must be zero or positive.")
        BigDecimal multa,

        @NotNull(message = "Status is required.")
        StatusPagamentoEnum status,

        @NotNull(message = "Contrato is required.")
        ContratoDto contrato

) {

    public PagamentoModel toModel() {

        PagamentoModel pagamento = new PagamentoModel();

        pagamento.setId(this.id);
        pagamento.setDataVencimento(this.dataVencimento);
        pagamento.setDataPagamento(this.dataPagamento);
        pagamento.setValor(this.valor);
        pagamento.setMulta(this.multa);
        pagamento.setStatus(this.status);

        if (this.contrato != null) {
            pagamento.setContrato(this.contrato.toModel());
        }

        return pagamento;
    }
}