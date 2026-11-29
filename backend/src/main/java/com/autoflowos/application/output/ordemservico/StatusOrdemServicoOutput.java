package com.autoflowos.application.output.ordemservico;

import com.autoflowos.domain.ordemservico.StatusOrdemServico;

import java.time.LocalDateTime;

public record StatusOrdemServicoOutput(
        String numeroOs,
        StatusOrdemServico status,
        LocalDateTime ultimaAtualizacao
) {
}
