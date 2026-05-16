package com.example.parking.domain.utils;

import java.util.regex.Pattern;

public class PlacaValidator {

    /**
     * REGEX PARA MOTOS E CARROS:
     * ^[A-Z]{3}   -> 3 letras iniciais
     * [0-9]       -> 1 número
     * [A-Z0-9]    -> Letra (Carro Mercosul) ou Número (Antigo/Moto)
     * [A-Z0-9]    -> Letra (Moto Mercosul) ou Número (Antigo/Carro)
     * [0-9]       -> 1 número final
     */
    private static final String REGEX_UNIFICADA = "^[A-Z]{3}[0-9][A-Z0-9]{2}[0-9]$";
    private static final Pattern PATTERN = Pattern.compile(REGEX_UNIFICADA);

    public boolean isValid(String placa) {
        if (placa == null || placa.isBlank()) {
            return false;
        }

        return PATTERN.matcher(placa).matches();
    }
}