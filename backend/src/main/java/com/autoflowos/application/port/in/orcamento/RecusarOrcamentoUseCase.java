package com.autoflowos.application.port.in.orcamento;

import com.autoflowos.domain.orcamento.Orcamento;

public interface RecusarOrcamentoUseCase {
    Orcamento execute(Orcamento orcamento, String motivo, String assinaturaNome);
}
