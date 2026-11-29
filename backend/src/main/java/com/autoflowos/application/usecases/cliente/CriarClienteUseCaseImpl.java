package com.autoflowos.application.usecases.cliente;

import com.autoflowos.application.exception.ClienteDuplicadoException;
import com.autoflowos.application.gateway.ClienteGateway;
import com.autoflowos.application.input.cliente.ClienteInput;
import com.autoflowos.application.output.cliente.ClienteOutput;
import com.autoflowos.application.port.in.cliente.CriarClienteUseCase;
import com.autoflowos.domain.cliente.Cliente;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class CriarClienteUseCaseImpl implements CriarClienteUseCase {

    private final ClienteGateway clienteGateway;

    @Override
    public ClienteOutput execute(ClienteInput input) {
        Cliente.criar(input.nome(), input.cpfCnpj(), input.telefone(), input.email());
        if (clienteGateway.existsByCpfCnpj(input.cpfCnpj())) {
            throw new ClienteDuplicadoException("CPF/CNPJ já cadastrado");
        }

        return clienteGateway.save(input);
    }
}
