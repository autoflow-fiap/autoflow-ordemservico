package com.autoflowos.application.port.in.ordemservico.acompanhamento;

import com.autoflowos.application.output.ordemservico.acompanhamento.AcompanhamentoOrdemServicoOutput;

import java.util.List;

public interface AcompanharOrdemServicoUseCase {
    List<AcompanhamentoOrdemServicoOutput> execute(String emailCliente);
}
