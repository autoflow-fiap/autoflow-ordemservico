package com.autoflowos.application.usecases.usuario;

import com.autoflowos.application.exception.ApplicationException;
import com.autoflowos.application.gateway.CurrentUserGateway;
import com.autoflowos.application.input.usuario.RegistroInput;
import com.autoflowos.application.output.security.CurrentUser;
import com.autoflowos.application.output.usuario.UsuarioOutput;
import com.autoflowos.application.port.in.usuario.CadastrarStaffUseCase;
import com.autoflowos.application.port.in.usuario.CadastrarUsuarioUseCase;
import com.autoflowos.application.transaction.TransactionalUseCase;
import com.autoflowos.domain.usuario.RoleEnum;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class CadastrarStaffUseCaseImpl implements CadastrarStaffUseCase {

    private final CadastrarUsuarioUseCase cadastrarUsuarioUseCase;
    private final CurrentUserGateway currentUserGateway;

    @TransactionalUseCase
    @Override
    public UsuarioOutput execute(RegistroInput request) {
        CurrentUser caller = currentUserGateway.getCurrentUser()
                .orElseThrow(() -> ApplicationException.unauthorized(
                        "Usuário não autenticado"
                ));

        RoleEnum callerRole = caller.role();

        if (RoleEnum.ATENDENTE.equals(callerRole)
                && (RoleEnum.ADMIN.equals(request.role())
                || RoleEnum.MECANICO.equals(request.role()))) {

            throw ApplicationException.forbidden(
                    "Atendente não pode cadastrar usuários com esta função");
        }

        return cadastrarUsuarioUseCase.execute(request);
    }
}
