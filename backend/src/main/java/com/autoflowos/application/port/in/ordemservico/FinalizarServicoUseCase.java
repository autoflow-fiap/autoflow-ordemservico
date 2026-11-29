package com.autoflowos.application.port.in.ordemservico;

import com.autoflowos.domain.ordemservico.OrdemServico;

public interface FinalizarServicoUseCase {
    OrdemServico execute(String numeroOs, Long servicoId);
}
