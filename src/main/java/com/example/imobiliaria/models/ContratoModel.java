package com.example.imobiliaria.models;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "TB_CONTRATO")
@Data
@NoArgsConstructor
public class ContratoModel implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate dataInicio;

    @Column(nullable = false)
    private LocalDate dataFim;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal valor;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private StatusContratoEnum status;

    @ManyToOne
    @JoinColumn(name = "inquilino", foreignKey = @ForeignKey(name = "FK_INQUILINO"), nullable = false)
    private ClienteModel inquilino;

    @ManyToOne
    @JoinColumn(name = "imovel", foreignKey = @ForeignKey(name = "FK_IMOVEL"), nullable = false)
    private ImovelModel imovel;

    @JsonIgnoreProperties("contrato")
    @OneToMany(mappedBy = "contrato", fetch = FetchType.LAZY)
    private List<PagamentoModel> pagamentos;
}
