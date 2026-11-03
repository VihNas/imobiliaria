package com.example.imobiliaria.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "TB_PAGAMENTO")
@Data
@NoArgsConstructor
public class PagamentoModel implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate dataVencimento;

    @Column
    private LocalDate dataPagamento;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal valor;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal multa;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private StatusPagamentoEnum status;

    @ManyToOne
    @JoinColumn(
            name = "contrato",
            foreignKey = @ForeignKey(name= "FK_CONTRATO"),
            nullable = false
    )
    private ContratoModel contrato;
}
