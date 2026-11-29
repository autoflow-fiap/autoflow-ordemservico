package com.autoflowos.application.usecases.servico;

import com.autoflowos.application.exception.ApplicationException;
import com.autoflowos.application.gateway.ServicoGateway;
import com.autoflowos.application.input.servico.ServicoInput;
import com.autoflowos.application.mapper.ServicoApplicationMapper;
import com.autoflowos.application.output.servico.ServicoOutput;
import com.autoflowos.application.port.in.servico.CriarServicoUseCase;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class CriarServicoUseCaseImpl implements CriarServicoUseCase {

    private final ServicoGateway servicoGateway;

    @Override
    public ServicoOutput execute(ServicoInput input) {
        if (servicoGateway.existsByNomeIgnoreCase(input.nome())) {
            throw ApplicationException.conflict("Serviço já foi cadastrado");
        }

        return ServicoApplicationMapper.toOutput(
                servicoGateway.save(ServicoApplicationMapper.toDomain(input)));
    }

}
