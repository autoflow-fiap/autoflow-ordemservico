package com.autoflowos.application.port.in.ordemservico.reparoadicional;

import com.autoflowos.domain.ordemservico.reparoadicional.ReparoAdicional;

import java.util.Optional;

public interface ConsultarReparoAdicionalPorOrcamentoUseCase {
    Optional<ReparoAdicional> execute(Long orcamentoId);
}
