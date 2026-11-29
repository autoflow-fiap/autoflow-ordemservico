package com.autoflowos.infrastructure.persistence.repository;

public interface TempoMedioServicoProjection {
    Long getServicoId();

    String getNomeServico();

    Long getQuantidadeExecucoes();

    Double getTempoMedioSegundos();
}
