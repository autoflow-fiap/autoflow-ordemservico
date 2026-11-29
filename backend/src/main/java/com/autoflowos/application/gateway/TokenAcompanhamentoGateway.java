package com.autoflowos.application.gateway;

import com.autoflowos.application.output.ordemservico.acompanhamento.TokenAcompanhamentoOutput;

public interface TokenAcompanhamentoGateway {

    TokenAcompanhamentoOutput gerar();

    String calcularHash(String token);
}