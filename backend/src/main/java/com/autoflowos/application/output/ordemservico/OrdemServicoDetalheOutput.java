package com.autoflowos.application.output.ordemservico;

import com.autoflowos.domain.orcamento.Orcamento;
import com.autoflowos.domain.ordemservico.OrdemServico;

public record OrdemServicoDetalheOutput(
        OrdemServico ordemServico,
        Orcamento orcamentoAtual
) {
}
