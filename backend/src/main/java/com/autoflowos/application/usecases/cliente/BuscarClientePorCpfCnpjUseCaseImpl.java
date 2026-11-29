package com.autoflowos.application.usecases.cliente;

import com.autoflowos.application.exception.ClienteNaoEncontradoException;
import com.autoflowos.application.gateway.ClienteGateway;
import com.autoflowos.application.output.cliente.ClienteOutput;
import com.autoflowos.application.port.in.cliente.BuscarClientePorCpfCnpjUseCase;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class BuscarClientePorCpfCnpjUseCaseImpl implements BuscarClientePorCpfCnpjUseCase {

    private final ClienteGateway clienteGateway;

    @Override
    public ClienteOutput execute(String cpfCnpj) {
        return clienteGateway.findByCpfCnpj(cpfCnpj)
                .orElseThrow(() -> new ClienteNaoEncontradoException(
                        "Cliente não encontrado com o CPF/CNPJ: " + cpfCnpj));
    }
}
