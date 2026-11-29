package com.autoflowos.application.usecases.pecainsumo;

import com.autoflowos.application.exception.ApplicationException;
import com.autoflowos.application.gateway.PecaInsumoGateway;
import com.autoflowos.application.input.pecainsumo.PecaInsumoInput;
import com.autoflowos.application.output.pecainsumo.PecaInsumoOutput;
import com.autoflowos.application.port.in.pecainsumo.CadastrarPecaInsumoUseCase;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class CadastrarPecaInsumoUseCaseImpl implements CadastrarPecaInsumoUseCase {

    private final PecaInsumoGateway pecaInsumoGateway;

    @Override
    public PecaInsumoOutput execute(PecaInsumoInput request) {

        if (pecaInsumoGateway.findByNomeIgnoreCase(request.nome()).isPresent()) {
            throw ApplicationException.badRequest("Peça/Insumo já foi cadastrado");
        }
        return pecaInsumoGateway.save(request);
    }
}
