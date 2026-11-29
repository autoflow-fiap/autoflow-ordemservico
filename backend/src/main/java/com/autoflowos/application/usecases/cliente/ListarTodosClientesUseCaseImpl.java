package com.autoflowos.application.usecases.cliente;

import com.autoflowos.application.gateway.ClienteGateway;
import com.autoflowos.application.output.cliente.ClienteOutput;
import com.autoflowos.application.port.in.cliente.ListarTodosClientesUseCase;
import lombok.RequiredArgsConstructor;

import java.util.List;


@RequiredArgsConstructor
public class ListarTodosClientesUseCaseImpl implements ListarTodosClientesUseCase {

    private final ClienteGateway clienteGateway;

    @Override
    public List<ClienteOutput> execute() {
        return clienteGateway.findAll();
    }
}
