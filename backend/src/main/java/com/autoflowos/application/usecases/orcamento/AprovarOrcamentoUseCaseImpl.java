package com.autoflowos.application.usecases.orcamento;

import com.autoflowos.application.exception.ApplicationException;
import com.autoflowos.application.gateway.OrcamentoGateway;
import com.autoflowos.application.gateway.OrdemServicoGateway;
import com.autoflowos.application.port.in.orcamento.AprovarOrcamentoUseCase;
import com.autoflowos.application.port.in.ordemservico.reparoadicional.AprovarReparoAdicionalPorOrcamentoUseCase;
import com.autoflowos.application.transaction.TransactionalUseCase;
import com.autoflowos.application.usecases.ordemservico.RegistrarHistoricoStatusOsService;
import com.autoflowos.domain.orcamento.Orcamento;
import com.autoflowos.domain.orcamento.StatusOrcamento;
import com.autoflowos.domain.ordemservico.OrdemServico;
import lombok.RequiredArgsConstructor;

import java.time.Clock;
import java.time.LocalDateTime;


@RequiredArgsConstructor
public class AprovarOrcamentoUseCaseImpl implements AprovarOrcamentoUseCase {

    private final AprovarReparoAdicionalPorOrcamentoUseCase aprovarReparoAdicionalPorOrcamentoUseCase;
    private final OrdemServicoGateway ordemServicoGateway;
    private final OrcamentoGateway orcamentoGateway;
    private final RegistrarHistoricoStatusOsService registrarHistoricoStatusOs;
    private final Clock clock;

    @TransactionalUseCase
    @Override
    public Orcamento execute(Orcamento orcamento, String assinaturaNome
    ) {
        if (orcamento.getStatus() == StatusOrcamento.APROVADO) {
            return orcamento;
        }
        if (orcamento.getStatus() == StatusOrcamento.REPROVADO) {
            throw ApplicationException.badRequest(
                    "Orçamento já recusado, não é possível aprovar");
        }
        if (orcamento.getStatus() != StatusOrcamento.DISPONIVEL) {
            throw ApplicationException.badRequest("Orçamento nao esta disponível");
        }

        orcamento.aprovar(assinaturaNome, LocalDateTime.now(clock));

        Orcamento orcamentoSalvo = orcamentoGateway.save(orcamento);

        if (aprovarReparoAdicionalPorOrcamentoUseCase.executeSeExistir(orcamento.getId())) {
            return orcamentoSalvo;
        }

        OrdemServico ordemServico = ordemServicoGateway.findById(orcamento.getOrdemServicoId())
                .orElseThrow(() -> ApplicationException.notFound("OS nao encontrada"));
        ordemServico.iniciarExecucao(LocalDateTime.now(clock));
        ordemServicoGateway.save(ordemServico);
        registrarHistoricoStatusOs.registrar(ordemServico);

        return orcamentoSalvo;
    }
}
