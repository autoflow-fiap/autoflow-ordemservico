package com.autoflowos.application.port.in.ordemservico.acompanhamento;

import com.autoflowos.domain.ordemservico.OrdemServico;

public interface EnviarLinkAcompanhamentoUseCase {
    void execute(OrdemServico ordemServico, String token);
}
