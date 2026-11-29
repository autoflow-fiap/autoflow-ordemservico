package com.autoflowos.application.usecases.ordemservico.acompanhamento;

import com.autoflowos.application.exception.ApplicationException;
import com.autoflowos.application.gateway.HistoricoStatusOsGateway;
import com.autoflowos.application.gateway.OrcamentoGateway;
import com.autoflowos.application.gateway.OrdemServicoGateway;
import com.autoflowos.application.gateway.VeiculoClienteGateway;
import com.autoflowos.application.output.ordemservico.acompanhamento.AcompanhamentoOrdemServicoOutput;
import com.autoflowos.application.output.ordemservico.acompanhamento.HistoricoStatusOsOutput;
import com.autoflowos.application.output.ordemservico.acompanhamento.OrcamentoResumoOutput;
import com.autoflowos.application.output.ordemservico.acompanhamento.ServicoSolicitadoOutput;
import com.autoflowos.application.port.in.ordemservico.acompanhamento.AcompanharOrdemServicoUseCase;
import com.autoflowos.application.usecases.ordemservico.StatusOrdemServicoMensagemPolicy;
import com.autoflowos.domain.orcamento.Orcamento;
import com.autoflowos.domain.orcamento.StatusOrcamento;
import com.autoflowos.domain.ordemservico.HistoricoStatusOs;
import com.autoflowos.domain.ordemservico.OrdemServico;
import lombok.RequiredArgsConstructor;

import java.util.List;


@RequiredArgsConstructor
public class AcompanharOrdemServicoUseCaseImpl implements AcompanharOrdemServicoUseCase {

    private final VeiculoClienteGateway clienteGateway;
    private final OrdemServicoGateway ordemServicoGateway;
    private final OrcamentoGateway orcamentoGateway;
    private final HistoricoStatusOsGateway historicoStatusOsGateway;

    @Override
        public List<AcompanhamentoOrdemServicoOutput> execute(String emailCliente) {
                Long clienteId = clienteGateway.findIdByUsuarioEmail(emailCliente)
                .orElseThrow(() -> ApplicationException.notFound(
                        "Cliente autenticado não encontrado."));

        return ordemServicoGateway
                .findByClienteIdOrderByDataAberturaDesc(clienteId)
                .stream()
                .map(this::montarAcompanhamento)
                .toList();
    }

    private AcompanhamentoOrdemServicoOutput montarAcompanhamento(
            OrdemServico ordemServico) {
        Orcamento orcamentoAtual = buscarOrcamentoAtual(ordemServico.getNumeroOs());
        List<HistoricoStatusOs> historico = historicoStatusOsGateway
                .findByNumeroOsOrderByRegistradoEmAsc(ordemServico.getNumeroOs());

        return new AcompanhamentoOrdemServicoOutput(
                ordemServico.getNumeroOs(),
                ordemServico.getVeiculoPlaca(),
                ordemServico.getStatus(),
                ordemServico.getDataAbertura(),
                ordemServico.getUltimaAtualizacao(),
                ordemServico.getServicosSolicitados().stream()
                        .map(ServicoSolicitadoOutput::from)
                        .toList(),
                orcamentoAtual == null ? null : OrcamentoResumoOutput.from(orcamentoAtual),
                orcamentoAtual == null ? null : orcamentoAtual.getStatus(),
                StatusOrdemServicoMensagemPolicy.mensagem(ordemServico.getStatus()),
                historico.stream().map(HistoricoStatusOsOutput::from).toList());
    }

    private Orcamento buscarOrcamentoAtual(String numeroOs) {
        return orcamentoGateway.findByNumeroOsAndStatus(numeroOs, StatusOrcamento.DISPONIVEL)
                .or(() -> orcamentoGateway.findTopByNumeroOsOrderByVersaoDesc(numeroOs))
                .orElse(null);
    }
}
