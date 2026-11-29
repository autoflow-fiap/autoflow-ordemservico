package com.autoflowos.application.port.in.veiculo;

import com.autoflowos.application.input.veiculo.PageInput;
import com.autoflowos.application.input.veiculo.VeiculoInput;
import com.autoflowos.application.output.veiculo.PageOutput;
import com.autoflowos.application.output.veiculo.VeiculoOutput;

public interface ListarVeiculosUseCase {
    PageOutput<VeiculoOutput> execute(VeiculoInput filtro, PageInput page);
}
