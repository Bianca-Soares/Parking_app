package com.example.parking.domain.utils.entities;

import java.math.BigDecimal;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "configuracoes_unidade")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ConfiguracaoUnidadeEntity {

    @Id
    private Long unidadeId; // Nosso identificador de isolamento operacional
    
    private BigDecimal valorPrimeiraHora;
    private BigDecimal valorFracao;
}