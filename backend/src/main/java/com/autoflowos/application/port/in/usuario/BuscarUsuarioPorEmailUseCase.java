package com.autoflowos.application.port.in.usuario;

import com.autoflowos.domain.usuario.Usuario;

public interface BuscarUsuarioPorEmailUseCase {
    Usuario execute(String email);
}
