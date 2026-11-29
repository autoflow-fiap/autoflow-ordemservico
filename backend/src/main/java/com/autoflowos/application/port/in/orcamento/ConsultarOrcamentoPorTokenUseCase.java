package com.autoflowos.application.port.in.orcamento;

import com.autoflowos.domain.orcamento.Orcamento;

public interface ConsultarOrcamentoPorTokenUseCase {
    Orcamento execute(Long id, String token);
}
