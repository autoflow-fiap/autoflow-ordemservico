package com.autoflowos.application.usecases.ordemservico.reparoadicional;

import com.autoflowos.application.port.in.ordemservico.reparoadicional.ConsultarReparoAdicionalPorOrcamentoUseCase;
import com.autoflowos.application.port.in.ordemservico.reparoadicional.RecusarReparoAdicionalPorOrcamentoUseCase;
import com.autoflowos.application.port.in.ordemservico.reparoadicional.RecusarReparoAdicionalUseCase;
import com.autoflowos.application.transaction.TransactionalUseCase;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class RecusarReparoAdicionalPorOrcamentoUseCaseImpl implements RecusarReparoAdicionalPorOrcamentoUseCase {

    private final ConsultarReparoAdicionalPorOrcamentoUseCase consultarPorOrcamentoUseCase;
    private final RecusarReparoAdicionalUseCase recusarReparoAdicionalUseCase;

    @TransactionalUseCase
    @Override
    public boolean executeSeExistir(Long orcamentoId, String motivo) {
        return consultarPorOrcamentoUseCase.execute(orcamentoId)
                .map(reparo -> {
                    recusarReparoAdicionalUseCase.execute(reparo.getId(), motivo);
                    return true;
                })
                .orElse(false);
    }
}
