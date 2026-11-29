package com.autoflowos.application.usecases.servico;

import com.autoflowos.application.exception.ApplicationException;
import com.autoflowos.application.gateway.ServicoGateway;
import com.autoflowos.application.input.servico.ServicoInput;
import com.autoflowos.application.mapper.ServicoApplicationMapper;
import com.autoflowos.application.output.servico.ServicoOutput;
import com.autoflowos.application.port.in.servico.AtualizarServicoUseCase;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class AtualizarServicoUseCaseImpl implements AtualizarServicoUseCase {

    private final ServicoGateway servicoGateway;

    @Override
    public ServicoOutput execute(Long id, ServicoInput input) {
        var existente = servicoGateway.findById(id)
                .orElseThrow(() -> ApplicationException.notFound(
                        "Serviço não encontrado com o ID: " + id));
        return ServicoApplicationMapper.toOutput(servicoGateway.update(
                ServicoApplicationMapper.toDomain(id, input, existente.ativo())));
    }

}
