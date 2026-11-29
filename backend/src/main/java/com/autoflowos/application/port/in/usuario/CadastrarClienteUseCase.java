package com.autoflowos.application.port.in.usuario;

import com.autoflowos.application.input.usuario.RegistroInput;
import com.autoflowos.application.output.cliente.ClienteOutput;
import com.autoflowos.domain.usuario.Usuario;

public interface CadastrarClienteUseCase {
    ClienteOutput execute(RegistroInput request, Usuario usuario);
}
