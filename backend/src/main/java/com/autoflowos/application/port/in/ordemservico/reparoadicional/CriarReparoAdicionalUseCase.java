package com.autoflowos.application.port.in.ordemservico.reparoadicional;

import com.autoflowos.application.input.ordemservico.reparoadicional.CriarReparoAdicionalCommand;
import com.autoflowos.application.output.ordemservico.reparoadicional.CriarReparoAdicionalOutput;

public interface CriarReparoAdicionalUseCase {
    CriarReparoAdicionalOutput execute(CriarReparoAdicionalCommand command);
}
