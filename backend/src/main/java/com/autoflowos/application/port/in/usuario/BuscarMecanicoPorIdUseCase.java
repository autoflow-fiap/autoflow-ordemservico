package com.autoflowos.application.port.in.usuario;

import com.autoflowos.domain.usuario.Usuario;

public interface BuscarMecanicoPorIdUseCase {
    Usuario execute(Long mecanicoId);
}
