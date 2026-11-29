package com.autoflowos.application.port.in.cliente;

import com.autoflowos.application.output.cliente.ClienteOutput;

public interface BuscarClientePorIdUseCase {
    ClienteOutput execute(Long id);
}
