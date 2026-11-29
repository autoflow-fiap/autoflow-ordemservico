package com.autoflowos.application.port.in.usuario;

import com.autoflowos.application.output.usuario.UsuarioOutput;

import java.util.List;

public interface ListarUsuariosUseCase {
    List<UsuarioOutput> execute();
}
