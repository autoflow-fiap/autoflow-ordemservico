package com.autoflowos.application.port.in.ordemservico.acompanhamento;

import com.autoflowos.application.output.ordemservico.acompanhamento.TokenAcompanhamentoOutput;

public interface GerarTokenAcompanhamentoUseCase {
    TokenAcompanhamentoOutput execute(Long ordemServicoId);
}
