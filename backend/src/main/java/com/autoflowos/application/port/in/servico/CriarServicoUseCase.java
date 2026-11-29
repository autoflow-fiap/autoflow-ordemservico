package com.autoflowos.application.port.in.servico;

import com.autoflowos.application.input.servico.ServicoInput;
import com.autoflowos.application.output.servico.ServicoOutput;

public interface CriarServicoUseCase {
    ServicoOutput execute(ServicoInput input);
}
