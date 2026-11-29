package com.autoflowos.infrastructure.orcamento;

import com.autoflowos.application.gateway.OrcamentoComplementarGateway;
import com.autoflowos.application.gateway.OrcamentoGateway;
import com.autoflowos.application.gateway.OrcamentoVersioningGateway;
import com.autoflowos.application.usecases.orcamento.OrcamentoFactory;
import com.autoflowos.domain.orcamento.Orcamento;
import com.autoflowos.domain.orcamento.TipoOrcamento;
import com.autoflowos.domain.ordemservico.OrdemServico;
import com.autoflowos.domain.ordemservico.reparoadicional.ReparoAdicional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class OrcamentoComplementarAdapter implements OrcamentoComplementarGateway {

    private final OrcamentoVersioningGateway versioningGateway;
    private final OrcamentoFactory factory;
    private final OrcamentoGateway orcamentoGateway;

    @Override
    public Orcamento criarESalvar(
            OrdemServico ordemServico,
            ReparoAdicional reparo,
            LocalDateTime criadoEm
    ) {
        int versao = versioningGateway.proximaVersao(ordemServico.getId(), TipoOrcamento.COMPLEMENTAR);
        Orcamento orcamento = factory.criarAdicionalDisponivel(
                ordemServico,
                reparo,
                versao,
                criadoEm
        );
        return orcamentoGateway.save(orcamento);
    }
}
