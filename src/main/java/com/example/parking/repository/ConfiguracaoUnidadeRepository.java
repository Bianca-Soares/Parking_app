package com.example.parking.repository;

import com.example.parking.domain.utils.entities.ConfiguracaoUnidadeEntity;

public interface ConfiguracaoUnidadeRepository {
    ConfiguracaoUnidadeEntity findByUnidadeId(Long unidadeId);
}