
package com.example.imobiliaria.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Entity
@Table(
        name = "TB_CLIENTE",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "TB_CLIENTE_UQ",
                        columnNames = {"documento"}
                )
        }
)
@Data
@NoArgsConstructor
public class ClienteModel implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 18)
    private String documento;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private TipoPessoaEnum tipoPessoa;

    @Column(nullable = false, length = 100)
    private String endereco;

    @Column(nullable = false, length = 15)
    private String telefone;

    @JsonIgnoreProperties("proprietario")
    @OneToMany(mappedBy = "proprietario", fetch = FetchType.LAZY)
    private List<ImovelModel> imoveis;

    @JsonIgnore
    @OneToMany(mappedBy = "inquilino", fetch = FetchType.LAZY)
    private List<ContratoModel> contratos;
}
