package com.autoflowos.application.usecases.pecainsumo;

import com.autoflowos.application.gateway.PecaInsumoGateway;
import com.autoflowos.application.output.pecainsumo.PecaInsumoOutput;
import com.autoflowos.application.port.in.pecainsumo.ListarPecaInsumoUseCase;
import lombok.RequiredArgsConstructor;

import java.util.List;


@RequiredArgsConstructor
public class ListarPecaInsumoUseCaseImpl implements ListarPecaInsumoUseCase {

    private final PecaInsumoGateway pecaInsumoGateway;

    @Override
    public List<PecaInsumoOutput> execute() {
        return pecaInsumoGateway.findAll();
    }
}
