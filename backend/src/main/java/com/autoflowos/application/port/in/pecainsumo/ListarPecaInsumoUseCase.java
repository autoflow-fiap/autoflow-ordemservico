package com.autoflowos.application.port.in.pecainsumo;

import com.autoflowos.application.output.pecainsumo.PecaInsumoOutput;

import java.util.List;

public interface ListarPecaInsumoUseCase {
    List<PecaInsumoOutput> execute();
}
