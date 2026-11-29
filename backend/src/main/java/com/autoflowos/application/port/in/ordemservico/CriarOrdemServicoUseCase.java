package com.autoflowos.application.port.in.ordemservico;

import com.autoflowos.application.input.ordemservico.CriarOrdemServicoCommand;
import com.autoflowos.application.output.ordemservico.OrdemServicoCriadaOutput;

public interface CriarOrdemServicoUseCase {
    OrdemServicoCriadaOutput execute(CriarOrdemServicoCommand command);
}
