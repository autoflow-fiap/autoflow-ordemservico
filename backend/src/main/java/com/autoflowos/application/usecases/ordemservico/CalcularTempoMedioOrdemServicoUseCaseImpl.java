package com.autoflowos.application.usecases.ordemservico;

import com.autoflowos.application.gateway.MetricsGateway;
import com.autoflowos.application.output.ordemservico.TempoMedioOrdemServicoOutput;
import com.autoflowos.application.port.in.ordemservico.CalcularTempoMedioOrdemServicoUseCase;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CalcularTempoMedioOrdemServicoUseCaseImpl implements CalcularTempoMedioOrdemServicoUseCase {

    private final MetricsGateway metricsGateway;

    @Override
    public TempoMedioOrdemServicoOutput execute() {
        MetricsGateway.TempoMedioOrdemServicoData metrica =
                metricsGateway.calcularTempoMedioOrdensServico();
        Double segundos = metrica.tempoMedioSegundos();

        return new TempoMedioOrdemServicoOutput(
                metrica.quantidadeOrdensFinalizadas(),
                segundos,
                segundos == null ? null : segundos / 60,
                segundos == null ? null : segundos / 3600
        );
    }
}
