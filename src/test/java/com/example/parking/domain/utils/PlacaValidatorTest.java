package com.example.parking.domain.utils;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PlacaValidatorTest {

    private final PlacaValidator validator = new PlacaValidator();

    @ParameterizedTest
    @ValueSource(strings = {"ABC1234", "KLY3290", "LPO9988"})
    @DisplayName("Deve validar placas no padrão antigo (AAA1234)")
    void deveValidarPadraoAntigo(String placa) {
        assertThat(validator.isValid(placa)).isTrue();
    }

    @ParameterizedTest
    @ValueSource(strings = {"ABC1D23", "BRA2E19", "ABC12A3"}) 
    @DisplayName("Deve validar placas no padrão Mercosul (Carros e Motos)")
    void deveValidarPadraoMercosul(String placa) {
        assertThat(validator.isValid(placa)).isTrue();
    }

    @ParameterizedTest
    @ValueSource(strings = {"ABC-1234", "ABC 1234", "ABCD123", "1234ABC", "A123BC4", "ABC12345"})
    @DisplayName("Deve rejeitar formatos inválidos, espaços ou caracteres especiais")
    void deveRejeitarFormatosInvalidos(String placa) {
        assertThat(validator.isValid(placa)).isFalse();
    }

    @Test
    @DisplayName("Deve retornar falso para placa nula ou vazia")
    void deveTratarNulosEVazios() {
        assertThat(validator.isValid(null)).isFalse();
        assertThat(validator.isValid("")).isFalse();
    }
}
