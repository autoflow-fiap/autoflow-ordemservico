package com.autoflowos.application.usecases.cliente;

import com.autoflowos.application.exception.ClienteNaoEncontradoException;
import com.autoflowos.application.gateway.ClienteGateway;
import com.autoflowos.application.output.cliente.ClienteOutput;
import com.autoflowos.application.port.in.cliente.BuscarClientePorIdUseCase;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class BuscarClientePorIdUseCaseImpl implements BuscarClientePorIdUseCase {

    private final ClienteGateway clienteGateway;

    @Override
    public ClienteOutput execute(Long id) {
        return clienteGateway.findById(id)
                .orElseThrow(() -> new ClienteNaoEncontradoException(
                        "Cliente não encontrado com o ID: " + id));
    }
}
