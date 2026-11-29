package com.autoflowos.application.usecases.usuario;

import com.autoflowos.application.exception.ApplicationException;
import com.autoflowos.application.gateway.UsuarioGateway;
import com.autoflowos.application.port.in.usuario.BuscarUsuarioPorEmailUseCase;
import com.autoflowos.domain.usuario.Usuario;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class BuscarUsuarioPorEmailUseCaseImpl implements BuscarUsuarioPorEmailUseCase {

    private final UsuarioGateway usuarioGateway;

    @Override
    public Usuario execute(String email) {

        return usuarioGateway.findByEmail(email)
                .orElseThrow(() -> ApplicationException.notFound(
                        "Usuário autenticado não encontrado."));
    }
}
