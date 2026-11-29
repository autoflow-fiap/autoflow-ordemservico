package com.autoflowos.application.port.in.ordemservico;

import com.autoflowos.domain.ordemservico.OrdemServico;

public interface AtribuirMecanicoUseCase {
    OrdemServico execute(String numeroOs, Long mecanicoId, String mecanicoEmail);
}
