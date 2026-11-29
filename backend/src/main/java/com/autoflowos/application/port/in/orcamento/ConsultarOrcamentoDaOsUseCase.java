package com.autoflowos.application.port.in.orcamento;

import com.autoflowos.domain.orcamento.Orcamento;

public interface ConsultarOrcamentoDaOsUseCase {
    Orcamento execute(Long id, String numeroOs);
}
