package com.autoflowos.application.usecases.usuario;

import com.autoflowos.application.exception.ApplicationException;
import com.autoflowos.application.input.usuario.RegistroInput;
import com.autoflowos.application.output.usuario.UsuarioOutput;
import com.autoflowos.application.port.in.usuario.CadastrarUsuarioPublicoUseCase;
import com.autoflowos.application.port.in.usuario.CadastrarUsuarioUseCase;
import com.autoflowos.domain.usuario.RoleEnum;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class CadastrarUsuarioPublicoUseCaseImpl implements CadastrarUsuarioPublicoUseCase {

    private final CadastrarUsuarioUseCase cadastrarUsuarioUseCase;

    @Override
    public UsuarioOutput execute(RegistroInput input) {
        if (!RoleEnum.CLIENTE.equals(input.role())) {
            throw ApplicationException.forbidden("Cadastro público permite apenas a role CLIENTE");
        }

        return cadastrarUsuarioUseCase.execute(input);
    }
}
