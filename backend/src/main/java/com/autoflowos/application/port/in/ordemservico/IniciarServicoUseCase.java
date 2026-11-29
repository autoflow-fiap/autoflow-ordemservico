package com.autoflowos.application.port.in.ordemservico;

import com.autoflowos.domain.ordemservico.OrdemServico;

public interface IniciarServicoUseCase {
    OrdemServico execute(String numeroOs, Long servicoId);
}
