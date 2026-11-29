package com.autoflowos.application.usecases.servico;

import com.autoflowos.application.gateway.ServicoGateway;
import com.autoflowos.application.input.servico.PageInput;
import com.autoflowos.application.mapper.ServicoApplicationMapper;
import com.autoflowos.application.output.servico.PageOutput;
import com.autoflowos.application.output.servico.ServicoOutput;
import com.autoflowos.application.port.in.servico.ListarServicosUseCase;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class ListarServicosUseCaseImpl implements ListarServicosUseCase {

    private final ServicoGateway servicoGateway;

    @Override
    public PageOutput<ServicoOutput> execute(PageInput page) {
        var result = servicoGateway.findAllByAtivoTrue(page);
        return new PageOutput<>(result.content().stream()
                .map(ServicoApplicationMapper::toOutput)
                .toList(), result.page(), result.size(), result.totalElements());
    }

}
