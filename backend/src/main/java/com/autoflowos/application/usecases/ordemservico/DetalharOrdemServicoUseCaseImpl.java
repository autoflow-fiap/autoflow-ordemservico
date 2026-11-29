package com.autoflowos.application.usecases.ordemservico;

import com.autoflowos.application.exception.ApplicationException;
import com.autoflowos.application.gateway.OrcamentoGateway;
import com.autoflowos.application.gateway.OrdemServicoGateway;
import com.autoflowos.application.output.ordemservico.OrdemServicoDetalheOutput;
import com.autoflowos.application.port.in.ordemservico.DetalharOrdemServicoUseCase;
import com.autoflowos.domain.orcamento.StatusOrcamento;
import com.autoflowos.domain.ordemservico.OrdemServico;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class DetalharOrdemServicoUseCaseImpl implements DetalharOrdemServicoUseCase {

    private final OrdemServicoGateway ordemServicoGateway;
    private final OrcamentoGateway orcamentoGateway;

    @Override
    public OrdemServicoDetalheOutput execute(String numeroOs) {
        OrdemServico ordemServico = ordemServicoGateway.findByNumeroOs(numeroOs)
                .orElseThrow(() -> ApplicationException.notFound(
                        "Ordem de serviço não encontrada."
                ));
        var orcamento = orcamentoGateway.findByNumeroOsAndStatus(numeroOs, StatusOrcamento.DISPONIVEL)
                .or(() -> orcamentoGateway.findTopByNumeroOsOrderByVersaoDesc(numeroOs))
                .orElse(null);
        return new OrdemServicoDetalheOutput(ordemServico, orcamento);
    }
}
