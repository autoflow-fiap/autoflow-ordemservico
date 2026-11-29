package com.autoflowos.application.usecases.servico;

import com.autoflowos.application.exception.ApplicationException;
import com.autoflowos.application.gateway.ServicoGateway;
import com.autoflowos.application.port.in.servico.InativarServicoUseCase;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class InativarServicoUseCaseImpl implements InativarServicoUseCase {

    private final ServicoGateway servicoGateway;

    @Override
    public void execute(Long id) {
        servicoGateway.findById(id)
                .orElseThrow(() -> ApplicationException.notFound(
                        "Serviço não encontrado com o ID: " + id));
        servicoGateway.inativar(id);
    }

}
