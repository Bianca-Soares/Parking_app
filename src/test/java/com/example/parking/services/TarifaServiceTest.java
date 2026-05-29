package com.example.parking.services;

import com.example.parking.services.TarifaService;
import com.example.parking.domain.utils.entities.ConfiguracaoUnidadeEntity;
import com.example.parking.repository.ConfiguracaoUnidadeRepository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class TarifaServiceTest {

    @InjectMocks
    private TarifaService tarifaService;

    @Mock
    private ConfiguracaoUnidadeRepository repository;

    private final Long UNIDADE_OPERACIONAL_ID = 1L;

    @ParameterizedTest
    @CsvSource({
        "0,   0.00,  'Carência exata (0 min)'",
        "15,  0.00,  'Limite da carência (15 min)'",
        "16,  10.00, 'Início da primeira hora (16 min)'",
        "60,  10.00, 'Limite da primeira hora (60 min)'",
        "61,  12.50, '1 hora + 1 minuto da fração (61 min)'",
        "75,  12.50, '1 hora + 1 fração exata (75 min)'",
        "76,  15.00, '1 hora + 1 fração completa + 1 minuto da próxima (76 min)'"
    })
    @DisplayName("Deve calcular o valor da tarifa respeitando as frações de 15 minutos e tolerâncias")
    void deveCalcularTarifaDeFormaProporcional(
            int minutosPermanencia,
            String valorEsperado,
            String cenario) {

        // Arrange
        LocalDateTime entrada =
            LocalDateTime.of(2026, 5, 27, 12, 0);

        LocalDateTime saida =
            entrada.plusMinutes(minutosPermanencia);

        // Simulando configuração recuperada do banco
        ConfiguracaoUnidadeEntity mockConfig =
            new ConfiguracaoUnidadeEntity();

        mockConfig.setUnidadeId(UNIDADE_OPERACIONAL_ID);
        mockConfig.setValorPrimeiraHora(new BigDecimal("10.00"));
        mockConfig.setValorFracao(new BigDecimal("2.50"));

        // Mock do repositório
        when(repository.findByUnidadeId(UNIDADE_OPERACIONAL_ID))
            .thenReturn(mockConfig);

        // Act
        BigDecimal valorCalculado =
            tarifaService.calcularValor(
                entrada,
                saida,
                UNIDADE_OPERACIONAL_ID
            );

        // Assert
        assertThat(valorCalculado)
            .as("Falha ao validar cenário: " + cenario)
            .isEqualByComparingTo(
                new BigDecimal(valorEsperado)
            );
    }
}
