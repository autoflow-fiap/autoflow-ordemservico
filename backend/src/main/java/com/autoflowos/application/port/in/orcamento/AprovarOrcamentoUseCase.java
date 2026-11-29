package com.autoflowos.application.port.in.orcamento;

import com.autoflowos.domain.orcamento.Orcamento;

public interface AprovarOrcamentoUseCase {
    Orcamento execute(Orcamento orcamento, String assinaturaNome);
}
