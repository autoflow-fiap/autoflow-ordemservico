package com.autoflowos.application.port.in.veiculo;

import com.autoflowos.application.output.veiculo.VeiculoOutput;

public interface BuscarVeiculoUseCase {
    VeiculoOutput execute(Long id);
}
