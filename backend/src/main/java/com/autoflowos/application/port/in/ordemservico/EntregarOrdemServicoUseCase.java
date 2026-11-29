package com.autoflowos.application.port.in.ordemservico;

import com.autoflowos.domain.ordemservico.OrdemServico;

public interface EntregarOrdemServicoUseCase {
    OrdemServico execute(String numeroOs);
}
