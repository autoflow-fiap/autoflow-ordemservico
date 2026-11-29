package com.autoflowos.application.usecases.pecainsumo;

import com.autoflowos.application.exception.ApplicationException;
import com.autoflowos.application.gateway.PecaInsumoGateway;
import com.autoflowos.application.output.pecainsumo.PecaInsumoOutput;
import com.autoflowos.application.port.in.pecainsumo.BuscarEAtualizarPecaInsumoPorIdUseCase;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class BuscarEAtualizarPecaInsumoPorIdUseCaseImpl implements BuscarEAtualizarPecaInsumoPorIdUseCase {


    private final PecaInsumoGateway pecaInsumoGateway;

    @Override
    public PecaInsumoOutput execute(Long id) {

        return pecaInsumoGateway.findById(id).orElseThrow(() ->
                ApplicationException.notFound(
                        "Peça/Insumo não encontrado com o ID: " + id));

    }

}
