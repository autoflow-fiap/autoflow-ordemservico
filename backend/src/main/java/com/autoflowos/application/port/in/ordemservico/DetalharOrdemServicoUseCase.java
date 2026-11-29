package com.autoflowos.application.port.in.ordemservico;

import com.autoflowos.application.output.ordemservico.OrdemServicoDetalheOutput;

public interface DetalharOrdemServicoUseCase {
    OrdemServicoDetalheOutput execute(String numeroOs);
}
