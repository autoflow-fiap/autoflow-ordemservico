package com.autoflowos.application.port.in.servico;

import com.autoflowos.application.output.servico.TempoMedioServicoMetricaOutput;

import java.util.List;

public interface CalcularTempoMedioServicoUseCase {
    List<TempoMedioServicoMetricaOutput> execute();
}
