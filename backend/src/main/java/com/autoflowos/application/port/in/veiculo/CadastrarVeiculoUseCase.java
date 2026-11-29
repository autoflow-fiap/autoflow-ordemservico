package com.autoflowos.application.port.in.veiculo;

import com.autoflowos.application.input.veiculo.CadastrarVeiculoCommand;
import com.autoflowos.application.output.veiculo.VeiculoOutput;

public interface CadastrarVeiculoUseCase {
    VeiculoOutput execute(CadastrarVeiculoCommand input);
}
