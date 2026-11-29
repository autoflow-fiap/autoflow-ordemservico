package com.autoflowos.application.output.ordemservico;

import com.autoflowos.domain.ordemservico.OrdemServico;

public record FinalizarDiagnosticoOutput(OrdemServico ordemServico, Long orcamentoId, String publicUrl) {
}
