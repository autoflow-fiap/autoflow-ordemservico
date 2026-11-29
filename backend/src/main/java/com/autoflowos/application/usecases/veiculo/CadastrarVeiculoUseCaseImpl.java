package com.autoflowos.application.usecases.veiculo;

import com.autoflowos.application.exception.ClienteNaoEncontradoException;
import com.autoflowos.application.exception.VeiculoDuplicadoException;
import com.autoflowos.application.gateway.VeiculoClienteGateway;
import com.autoflowos.application.gateway.VeiculoGateway;
import com.autoflowos.application.input.veiculo.CadastrarVeiculoCommand;
import com.autoflowos.application.output.veiculo.VeiculoOutput;
import com.autoflowos.application.policy.PlacaPolicy;
import com.autoflowos.application.port.in.veiculo.CadastrarVeiculoUseCase;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class CadastrarVeiculoUseCaseImpl implements CadastrarVeiculoUseCase {

    private final VeiculoGateway veiculoGateway;
    private final VeiculoClienteGateway clienteGateway;

    @Override
    public VeiculoOutput execute(CadastrarVeiculoCommand input) {
        Long clienteId = clienteGateway.findIdByCpfCnpj(input.cpfCnpj())
                .orElseThrow(() -> new ClienteNaoEncontradoException(
                        "Cliente não encontrado com o CPF/CNPJ: " + input.cpfCnpj()));

        String placa = PlacaPolicy.normalizar(input.placa());
        if (veiculoGateway.existsByPlaca(placa)) {
            throw new VeiculoDuplicadoException(
                    "Já existe um veículo cadastrado com a placa: " + input.placa());
        }

        CadastrarVeiculoCommand inputNormalizado = new CadastrarVeiculoCommand(
                input.cpfCnpj(),
                placa,
                input.marca(),
                input.modelo(),
                input.ano());

        return veiculoGateway.save(inputNormalizado, clienteId);
    }
}
