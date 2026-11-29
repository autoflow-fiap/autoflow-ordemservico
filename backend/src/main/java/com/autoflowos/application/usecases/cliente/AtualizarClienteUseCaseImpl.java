package com.autoflowos.application.usecases.cliente;

import com.autoflowos.application.exception.ClienteDuplicadoException;
import com.autoflowos.application.exception.ClienteNaoEncontradoException;
import com.autoflowos.application.gateway.ClienteGateway;
import com.autoflowos.application.input.cliente.ClienteInput;
import com.autoflowos.application.output.cliente.ClienteOutput;
import com.autoflowos.application.port.in.cliente.AtualizarClienteUseCase;
import com.autoflowos.domain.cliente.Cliente;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class AtualizarClienteUseCaseImpl implements AtualizarClienteUseCase {

    private final ClienteGateway clienteGateway;

    @Override
    public ClienteOutput execute(Long id, ClienteInput input) {
        var atual = clienteGateway.findById(id)
                .orElseThrow(() -> new ClienteNaoEncontradoException(
                        "Cliente não encontrado com o ID: " + id));

        Cliente.reconstituir(
                atual.id(),
                atual.nome(),
                atual.cpfCnpj(),
                atual.telefone(),
                atual.email(),
                atual.status()
        ).atualizar(input.nome(), input.cpfCnpj(), input.telefone(), input.email());

        if (clienteGateway.existsByCpfCnpjAndIdNot(input.cpfCnpj(), id)) {
            throw new ClienteDuplicadoException("CPF/CNPJ já cadastrado");
        }

        return clienteGateway.update(id, input);
    }
}
