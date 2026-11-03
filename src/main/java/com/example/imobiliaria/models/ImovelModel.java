package com.example.imobiliaria.models;


import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

@Entity
@Table(
        name = "TB_IMOVEL",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "TB_IMOVEL_UQ",
                        columnNames = {"endereco"}
                )
        }
)
@Data
@NoArgsConstructor
public class ImovelModel implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String endereco;

    @Column(nullable = false, length = 50)
    private String tipoImovel;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal valor;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private StatusImovelEnum status;

    @ManyToOne
    @JoinColumn(name = "proprietario", foreignKey = @ForeignKey(name = "FK_PROPRIETARIO"), nullable = false)
    private ClienteModel proprietario;
}