package com.autoflowos.application.usecases.usuario;

import com.autoflowos.application.gateway.AuthenticationGateway;
import com.autoflowos.application.gateway.TokenGateway;
import com.autoflowos.application.gateway.UsuarioGateway;
import com.autoflowos.application.input.usuario.LoginInput;
import com.autoflowos.application.output.usuario.LoginOutput;
import com.autoflowos.application.port.in.usuario.LoginUsuarioUseCase;
import com.autoflowos.domain.usuario.Usuario;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class LoginUsuarioUseCaseImpl implements LoginUsuarioUseCase {

    private final AuthenticationGateway authenticationGateway;
    private final UsuarioGateway usuarioGateway;
    private final TokenGateway tokenGateway;

    @Override
    public LoginOutput execute(LoginInput input) {

        authenticationGateway.authenticate(input.cpfCnpj(), input.senha());

        Usuario usuario = usuarioGateway
                .findByCpfCnpj(input.cpfCnpj())
                .orElseThrow();

        return new LoginOutput(tokenGateway.generateToken(
                usuario.getCpfCnpj(),
                usuario.getRole().name()
        ));
    }
}
