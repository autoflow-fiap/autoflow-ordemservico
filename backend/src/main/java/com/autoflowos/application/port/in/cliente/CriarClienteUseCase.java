package com.autoflowos.application.port.in.cliente;

import com.autoflowos.application.input.cliente.ClienteInput;
import com.autoflowos.application.output.cliente.ClienteOutput;

public interface CriarClienteUseCase {
    ClienteOutput execute(ClienteInput input);
}
