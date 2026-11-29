package com.autoflowos.infrastructure.persistence.repository;

public interface TempoMedioOrdemServicoProjection {
    Long getQuantidadeOrdensFinalizadas();

    Double getTempoMedioSegundos();
}
