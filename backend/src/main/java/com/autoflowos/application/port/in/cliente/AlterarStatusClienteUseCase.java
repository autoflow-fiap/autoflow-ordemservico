package com.autoflowos.application.port.in.cliente;

import com.autoflowos.application.input.cliente.ClienteStatusInput;
import com.autoflowos.application.output.cliente.ClienteOutput;

public interface AlterarStatusClienteUseCase {
    ClienteOutput execute(Long id, ClienteStatusInput input);
}
