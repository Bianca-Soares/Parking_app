package com.example.parking.domain.utils;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PlacaValidatorTest {

    private final PlacaValidator validator = new PlacaValidator();

    @Test
    @DisplayName("Deve retornar falso para placa nula ou vazia")
    void deveTratarNulosEVazios() {
        assertThat(validator.isValid(null)).isFalse();
        assertThat(validator.isValid("")).isFalse();
    }

    @ParameterizedTest(name = "[{index}] placa='{0}' - somente espaços")
    @ValueSource(strings = {"   "})
    @DisplayName("Deve rejeitar placas contendo somente espaços")
    void deveRejeitarPlacasComApenasEspacos(String placa) {
        assertThat(validator.isValid(placa))
                .as("A placa contendo apenas espaços deveria ser inválida")
                .isFalse();
    }

    @ParameterizedTest(name = "[{index}] placa={0} - placa incompleta")
    @ValueSource(strings = {"ABC1D2"})
    @DisplayName("Deve rejeitar placas incompletas com menos de sete caracteres")
    void deveRejeitarPlacasIncompletas(String placa) {
        assertThat(validator.isValid(placa))
                .as("A placa '%s' deveria ser rejeitada por possuir menos de sete caracteres", placa)
                .isFalse();
    }

    @ParameterizedTest(name = "[{index}] placa={0} - formato inválido")
    @ValueSource(strings = {
        "ABC12A3",
        "ABC12345",
        "123ABCD",
        "A1B2C3D",
    })
    @DisplayName("Deve rejeitar placas fora do padrão")
    void deveRejeitarPlacasForaDoPadrao(String placa) {
        assertThat(validator.isValid(placa))
                .as("A placa '%s' deveria ser inválida", placa)
                .isFalse();
    }

    @ParameterizedTest(name = "[{index}] placa={0} - padrão antigo")
    @ValueSource(strings = {
        "ABC1234",
        "KLY3290",
        "LPO9988"
    })
    @DisplayName("Deve validar placas no padrão antigo (AAA1234)")
    void deveValidarPadraoAntigo(String placa) {
        assertThat(validator.isValid(placa))
                .as("A placa '%s' deveria ser válida no padrão antigo", placa)
                .isTrue();
    }

    @ParameterizedTest(name = "[{index}] placa={0} - padrão Mercosul")
    @ValueSource(strings = {
        "ABC1D23",
        "BRA2E19",
        "XYZ9K87"
    })
    @DisplayName("Deve validar placas no padrão Mercosul")
    void deveValidarPadraoMercosul(String placa) {
        assertThat(validator.isValid(placa))
                .as("A placa '%s' deveria ser válida no padrão Mercosul", placa)
                .isTrue();
    }

    @ParameterizedTest(name = "[{index}] placa={0} - formato inválido")
    @ValueSource(strings = {
        "ABC-1234",
        "ABC 1234",
        "ABCD123",
        "1234ABC",
        "A123BC4",
        "ABC12345"
    })
    @DisplayName("Deve rejeitar formatos inválidos, espaços ou caracteres especiais")
    void deveRejeitarFormatosInvalidos(String placa) {
        assertThat(validator.isValid(placa))
                .as("A placa '%s' deveria ser rejeitada", placa)
                .isFalse();
    }
}