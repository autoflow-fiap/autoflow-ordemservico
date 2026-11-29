package com.autoflowos.application.gateway;

import com.autoflowos.domain.orcamento.Orcamento;

public interface OrcamentoDocumentoGateway {

    byte[] gerarPdf(Orcamento orcamento);
}
