package com.autoflowos.application.port.in.ordemservico;

import com.autoflowos.application.output.ordemservico.StatusOrdemServicoOutput;

public interface ConsultarStatusOrdemServicoUseCase {
    StatusOrdemServicoOutput execute(String numeroOs, String emailUsuarioAutenticado);
}
