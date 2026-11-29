package com.autoflowos.application.port.in.veiculo;

import com.autoflowos.application.input.veiculo.VeiculoInput;
import com.autoflowos.application.output.veiculo.VeiculoOutput;

public interface AtualizarVeiculoUseCase {
    VeiculoOutput execute(Long id, VeiculoInput input);
}
