package com.autoflowos.application.usecases.usuario;

import com.autoflowos.application.exception.ApplicationException;
import com.autoflowos.application.gateway.UsuarioGateway;
import com.autoflowos.application.port.in.usuario.BuscarMecanicoPorIdUseCase;
import com.autoflowos.domain.usuario.RoleEnum;
import com.autoflowos.domain.usuario.Usuario;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class BuscarMecanicoPorIdUseCaseImpl implements BuscarMecanicoPorIdUseCase {

    private final UsuarioGateway usuarioGateway;

    @Override
    public Usuario execute(Long mecanicoId) {

        Usuario usuario = usuarioGateway.findById(mecanicoId)
                .orElseThrow(() -> ApplicationException.notFound(
                        "Mecânico não encontrado."));

        if (!RoleEnum.MECANICO.equals(usuario.getRole())) {
            throw ApplicationException.badRequest(
                    "Usuário informado não é um mecânico."
            );
        }

        return usuario;
    }
}
