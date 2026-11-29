package com.autoflowos.presentation.ordemservico.response;

import com.autoflowos.application.output.ordemservico.FinalizarDiagnosticoOutput;

public record FinalizarDiagnosticoResponse(OrdemServicoResponse ordemServico, Long orcamentoId, String publicUrl) {

    public static FinalizarDiagnosticoResponse from(FinalizarDiagnosticoOutput result) {
        return new FinalizarDiagnosticoResponse(
                OrdemServicoResponse.fromDomain(result.ordemServico()),
                result.orcamentoId(),
                result.publicUrl()
        );
    }
}
