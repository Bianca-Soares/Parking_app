package com.example.parking.domain.utils;

import java.util.regex.Pattern;

public class PlacaValidator {

    /**
     * Valida placas brasileiras nos padrões antigo e Mercosul.
     *
     * PADRÃO ANTIGO: LLLNNNN
     * Exemplo: ABC1234
     *
     * PADRÃO MERCOSUL: LLLNLNN
     * Exemplo: ABC1D23
     *
     * L = Letra maiúscula (A-Z)
     * N = Número (0-9)
     *
     * Estrutura da regex:
     * ^[A-Z]{3}       -> 3 letras iniciais
     * (               -> Início dos formatos alternativos
     *   [0-9]{4}      -> Padrão antigo: 4 números
     *   |             -> OU
     *   [0-9][A-Z][0-9]{2} -> Padrão Mercosul
     * )               -> Fim dos formatos alternativos
     * $               -> Fim da string
     * Referência oficial: Resolução CONTRAN nº 969/2022.
     */
    private static final String REGEX_UNIFICADA = "^[A-Z]{3}([0-9]{4}|[0-9][A-Z][0-9]{2})$";

    private static final Pattern PATTERN = Pattern.compile(REGEX_UNIFICADA);

    public boolean isValid(String placa) {
        if (placa == null || placa.isBlank()) {
            return false;
        }

        return PATTERN.matcher(placa).matches();
    }
}