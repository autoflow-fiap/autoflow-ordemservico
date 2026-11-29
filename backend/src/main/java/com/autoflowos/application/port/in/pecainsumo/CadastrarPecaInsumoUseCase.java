package com.autoflowos.application.port.in.pecainsumo;

import com.autoflowos.application.input.pecainsumo.PecaInsumoInput;
import com.autoflowos.application.output.pecainsumo.PecaInsumoOutput;

public interface CadastrarPecaInsumoUseCase {
    PecaInsumoOutput execute(PecaInsumoInput request);
}
