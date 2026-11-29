package com.autoflowos.application.usecases.servico;

import com.autoflowos.application.exception.ApplicationException;
import com.autoflowos.application.gateway.ServicoGateway;
import com.autoflowos.application.mapper.ServicoApplicationMapper;
import com.autoflowos.application.output.servico.ServicoOutput;
import com.autoflowos.application.port.in.servico.BuscarServicoPorIdUseCase;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class BuscarServicoPorIdUseCaseImpl implements BuscarServicoPorIdUseCase {

    private final ServicoGateway servicoGateway;

    @Override
    public ServicoOutput execute(Long id) {
        return servicoGateway.findById(id)
                .map(ServicoApplicationMapper::toOutput)
                .orElseThrow(() -> ApplicationException.notFound(
                        "Serviço não encontrado com o ID: " + id));
    }

}
