package com.autoflowos.presentation.ordemservico.response;

import com.autoflowos.application.output.ordemservico.StatusOrdemServicoOutput;
import com.autoflowos.domain.ordemservico.StatusOrdemServico;

import java.time.LocalDateTime;

public record StatusOrdemServicoResponse(
        String numeroOs,
        StatusOrdemServico status,
        LocalDateTime ultimaAtualizacao
) {
    public static StatusOrdemServicoResponse from(StatusOrdemServicoOutput output) {
        return new StatusOrdemServicoResponse(
                output.numeroOs(),
                output.status(),
                output.ultimaAtualizacao());
    }
}
