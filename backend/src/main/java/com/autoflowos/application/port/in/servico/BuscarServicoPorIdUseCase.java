package com.autoflowos.application.port.in.servico;

import com.autoflowos.application.output.servico.ServicoOutput;

public interface BuscarServicoPorIdUseCase {
    ServicoOutput execute(Long id);
}
