package com.autoflowos.application.port.in.servico;

import com.autoflowos.application.input.servico.PageInput;
import com.autoflowos.application.output.servico.PageOutput;
import com.autoflowos.application.output.servico.ServicoOutput;

public interface ListarServicosUseCase {
    PageOutput<ServicoOutput> execute(PageInput page);
}
