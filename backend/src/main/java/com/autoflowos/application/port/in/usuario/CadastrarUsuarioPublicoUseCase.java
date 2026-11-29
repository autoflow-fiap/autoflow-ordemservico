package com.autoflowos.application.port.in.usuario;

import com.autoflowos.application.input.usuario.RegistroInput;
import com.autoflowos.application.output.usuario.UsuarioOutput;

public interface CadastrarUsuarioPublicoUseCase {
    UsuarioOutput execute(RegistroInput input);
}
