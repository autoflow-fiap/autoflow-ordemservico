package com.autoflowos.application.port.in.ordemservico.acompanhamento;

import com.autoflowos.application.output.ordemservico.acompanhamento.AcompanhamentoPublicoOutput;

public interface ConsultarAcompanhamentoPublicoUseCase {
    AcompanhamentoPublicoOutput execute(String token);
}
