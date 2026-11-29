package com.autoflowos.application.port.in.pecainsumo;

import com.autoflowos.application.output.pecainsumo.PecaInsumoOutput;

public interface BuscarPecaInsumoPorIdUseCase {
    PecaInsumoOutput execute(Long id);
}
