package com.autoflowos.application.usecases.ordemservico.reparoadicional;

import com.autoflowos.application.gateway.OrcamentoComplementarGateway;
import com.autoflowos.domain.orcamento.Orcamento;
import com.autoflowos.domain.ordemservico.OrdemServico;
import com.autoflowos.domain.ordemservico.reparoadicional.ReparoAdicional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CriarOrcamentoReparoAdicionalService {

    private final OrcamentoComplementarGateway gateway;

    public CriarOrcamentoReparoAdicionalService(OrcamentoComplementarGateway gateway) {
        this.gateway = gateway;
    }

    public Orcamento criar(OrdemServico ordemServico, ReparoAdicional reparo, LocalDateTime dataHora) {
        return gateway.criarESalvar(ordemServico, reparo, dataHora);
    }
}
