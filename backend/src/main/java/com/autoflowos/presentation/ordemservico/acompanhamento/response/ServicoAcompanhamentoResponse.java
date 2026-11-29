package com.autoflowos.presentation.ordemservico.acompanhamento.response;

import com.autoflowos.domain.ordemservico.StatusServicoOs;

import java.math.BigDecimal;

public record ServicoAcompanhamentoResponse(
        Long id,
        String nome,
        BigDecimal valor,
        StatusServicoOs status
) {
}