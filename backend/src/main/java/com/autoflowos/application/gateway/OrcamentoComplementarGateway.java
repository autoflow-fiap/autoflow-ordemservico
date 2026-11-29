package com.autoflowos.application.gateway;

import com.autoflowos.domain.orcamento.Orcamento;
import com.autoflowos.domain.ordemservico.OrdemServico;
import com.autoflowos.domain.ordemservico.reparoadicional.ReparoAdicional;

import java.time.LocalDateTime;

public interface OrcamentoComplementarGateway {

    Orcamento criarESalvar(
            OrdemServico ordemServico,
            ReparoAdicional reparo,
            LocalDateTime criadoEm
    );
}
