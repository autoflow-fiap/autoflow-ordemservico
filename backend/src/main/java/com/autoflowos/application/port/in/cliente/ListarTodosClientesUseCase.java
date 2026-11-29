package com.autoflowos.application.port.in.cliente;

import com.autoflowos.application.output.cliente.ClienteOutput;

import java.util.List;

public interface ListarTodosClientesUseCase {
    List<ClienteOutput> execute();
}
