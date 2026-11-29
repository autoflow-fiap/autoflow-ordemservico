package com.autoflowos.presentation.ordemservico.acompanhamento.response;

import com.autoflowos.domain.ordemservico.HistoricoStatusOs;
import com.autoflowos.domain.ordemservico.StatusOrdemServico;

import java.time.LocalDateTime;

public record HistoricoStatusOsResponse(
        StatusOrdemServico status,
        String mensagemCliente,
        LocalDateTime registradoEm
) {
    public static HistoricoStatusOsResponse from(HistoricoStatusOs historico) {
        return new HistoricoStatusOsResponse(
                historico.getStatus(),
                historico.getMensagemCliente(),
                historico.getRegistradoEm()
        );
    }
}
