package com.autoflowos.application.usecases.usuario;

import com.autoflowos.application.exception.ApplicationException;
import com.autoflowos.application.gateway.ClienteGateway;
import com.autoflowos.application.input.cliente.ClienteInput;
import com.autoflowos.application.input.usuario.RegistroInput;
import com.autoflowos.application.output.cliente.ClienteOutput;
import com.autoflowos.application.port.in.usuario.CadastrarClienteUseCase;
import com.autoflowos.application.transaction.TransactionalUseCase;
import com.autoflowos.domain.usuario.Usuario;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class CadastrarClienteUseCaseImpl implements CadastrarClienteUseCase {

    private final ClienteGateway clienteGateway;

    @TransactionalUseCase
    @Override
    public ClienteOutput execute(
            RegistroInput request,
            Usuario usuario) {

        if (clienteGateway.existsByCpfCnpj(request.cpfCnpj())) {
            throw ApplicationException.conflict("CPF/CNPJ já cadastrado");
        }

        ClienteInput input = new ClienteInput(
                request.nome(),
                request.cpfCnpj(),
                request.telefone(),
                request.email(),
                usuario.getId());

        return clienteGateway.save(input);
    }
}
