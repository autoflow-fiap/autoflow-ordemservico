package com.autoflowos.application.input.orcamento;

import com.autoflowos.domain.orcamento.StatusOrcamento;
import com.autoflowos.domain.orcamento.TipoOrcamento;

public record OrcamentoFiltro(
        StatusOrcamento status,
        String numeroOs,
        String placa,
        String clienteEmail,
        String clienteDocumento,
        TipoOrcamento tipo
) {
}
