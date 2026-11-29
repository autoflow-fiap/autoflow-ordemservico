package com.autoflowos.application.output.ordemservico;

import com.autoflowos.domain.ordemservico.OrdemServico;

public record OrdemServicoCriadaOutput(OrdemServico ordemServico, String tokenAcompanhamento) {
}
