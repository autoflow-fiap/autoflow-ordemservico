package com.autoflowos.application.usecases.veiculo;

import com.autoflowos.application.exception.VeiculoNaoEncontradoException;
import com.autoflowos.application.gateway.VeiculoGateway;
import com.autoflowos.application.output.veiculo.VeiculoOutput;
import com.autoflowos.application.port.in.veiculo.BuscarVeiculoUseCase;
import com.autoflowos.application.security.AuthorizationService;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class BuscarVeiculoUseCaseImpl implements BuscarVeiculoUseCase {

    private final VeiculoGateway veiculoGateway;
    private final AuthorizationService authorizationService;

    @Override
    public VeiculoOutput execute(Long id) {
        VeiculoOutput veiculo = veiculoGateway.findById(id)
                .orElseThrow(() -> new VeiculoNaoEncontradoException(
                        "Veículo não encontrado com o ID: " + id));

        authorizationService.validarPermissao(veiculo);
        return veiculo;
    }
}
