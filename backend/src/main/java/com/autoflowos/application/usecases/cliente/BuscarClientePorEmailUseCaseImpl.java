package com.autoflowos.application.usecases.cliente;

import com.autoflowos.application.exception.ClienteNaoEncontradoException;
import com.autoflowos.application.gateway.ClienteGateway;
import com.autoflowos.application.output.cliente.ClienteOutput;
import com.autoflowos.application.port.in.cliente.BuscarClientePorEmailUseCase;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class BuscarClientePorEmailUseCaseImpl implements BuscarClientePorEmailUseCase {

    private final ClienteGateway clienteGateway;

    @Override
    public ClienteOutput execute(String email) {
        return clienteGateway.findByUsuarioEmail(email)
                .orElseThrow(() -> new ClienteNaoEncontradoException("Cliente não encontrado"));
    }
}
