package com.autoflowos.application.usecases.ordemservico.reparoadicional;

import com.autoflowos.application.gateway.ReparoAdicionalGateway;
import com.autoflowos.application.port.in.ordemservico.reparoadicional.ConsultarReparoAdicionalPorOrcamentoUseCase;
import com.autoflowos.domain.ordemservico.reparoadicional.ReparoAdicional;
import lombok.RequiredArgsConstructor;

import java.util.Optional;


@RequiredArgsConstructor
public class ConsultarReparoAdicionalPorOrcamentoUseCaseImpl implements ConsultarReparoAdicionalPorOrcamentoUseCase {

    private final ReparoAdicionalGateway reparoAdicionalGateway;

    @Override
    public Optional<ReparoAdicional> execute(Long orcamentoId) {
        return reparoAdicionalGateway.findByOrcamentoId(orcamentoId);
    }
}
