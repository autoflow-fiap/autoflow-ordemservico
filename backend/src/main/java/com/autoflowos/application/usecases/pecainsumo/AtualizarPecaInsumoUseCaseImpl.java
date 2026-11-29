package com.autoflowos.application.usecases.pecainsumo;

import com.autoflowos.application.exception.ApplicationException;
import com.autoflowos.application.gateway.PecaInsumoGateway;
import com.autoflowos.application.input.pecainsumo.PecaInsumoInput;
import com.autoflowos.application.output.pecainsumo.PecaInsumoOutput;
import com.autoflowos.application.port.in.pecainsumo.AtualizarPecaInsumoUseCase;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class AtualizarPecaInsumoUseCaseImpl implements AtualizarPecaInsumoUseCase {

    private final PecaInsumoGateway pecaInsumoGateway;

    @Override
    public PecaInsumoOutput execute(
            Long id,
            PecaInsumoInput request) {

        pecaInsumoGateway.findById(id).orElseThrow(() ->
                ApplicationException.notFound(
                        "Peça/Insumo não encontrado com o ID: " + id));
        return pecaInsumoGateway.update(id, request);
    }
}
