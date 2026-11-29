package com.autoflowos.application.input.ordemservico;

import com.autoflowos.domain.ordemservico.StatusOrdemServico;

public record OrdemServicoFiltroInput(String cliente, String numeroOs, StatusOrdemServico status) {
}
