package com.example.parking.services;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import com.example.parking.domain.utils.entities.ConfiguracaoUnidadeEntity;
import com.example.parking.repository.ConfiguracaoUnidadeRepository;

public class TarifaService {
private final ConfiguracaoUnidadeRepository repository;

    public TarifaService(ConfiguracaoUnidadeRepository repository) {
        this.repository = repository;
    }

    public BigDecimal calcularValor(LocalDateTime entrada, LocalDateTime saida, Long unidadeId) {
        // 1. Recupera as configurações da unidade salvaguardando o isolamento de dados
        ConfiguracaoUnidadeEntity entity = repository.findByUnidadeId(unidadeId);
        
        if (entity == null) {
            throw new IllegalArgumentException("Configuração não encontrada para a unidade: " + unidadeId);
        }

        // 2. Calcula o tempo total em minutos
        long minutosTotais = ChronoUnit.MINUTES.between(entrada, saida);

        // REGRA 1: Carência (Tempo <= 15 min)
        if (minutosTotais <= 15) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }

        // REGRA 2: Primeira Hora Cheia (De 16 a 60 min)
        if (minutosTotais <= 60) {
            return entity.getValorPrimeiraHora().setScale(2, RoundingMode.HALF_UP);
        }

        // REGRA 3: Frações Adicionais (Após 60 min)
        long minutosExcedentes = minutosTotais - 60;
        
        // Algoritmo puramente financeiro com BigDecimal para poupar CPU
        BigDecimal fracoesAdicionais = BigDecimal.valueOf(minutosExcedentes)
                .divide(BigDecimal.valueOf(15), 0, RoundingMode.CEILING);

        BigDecimal valorFracoes = entity.getValorFracao().multiply(fracoesAdicionais);

        // Valor Final = Primeira Hora + Valor das Frações Excedentes
        return entity.getValorPrimeiraHora().add(valorFracoes).setScale(2, RoundingMode.HALF_UP);
    }
}
