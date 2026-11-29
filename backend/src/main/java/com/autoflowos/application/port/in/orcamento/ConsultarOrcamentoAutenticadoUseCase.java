package com.autoflowos.application.port.in.orcamento;

import com.autoflowos.domain.orcamento.Orcamento;

public interface ConsultarOrcamentoAutenticadoUseCase {
    Orcamento execute(Long id, String email);
}
