package com.autoflowos.application.port.in.usuario;

import com.autoflowos.application.input.usuario.LoginInput;
import com.autoflowos.application.output.usuario.LoginOutput;

public interface LoginUsuarioUseCase {
    LoginOutput execute(LoginInput input);
}
