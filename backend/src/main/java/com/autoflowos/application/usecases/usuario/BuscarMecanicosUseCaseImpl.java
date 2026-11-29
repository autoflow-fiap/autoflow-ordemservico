package com.autoflowos.application.usecases.usuario;

import com.autoflowos.application.gateway.UsuarioGateway;
import com.autoflowos.application.mapper.UsuarioApplicationMapper;
import com.autoflowos.application.output.usuario.UsuarioOutput;
import com.autoflowos.application.port.in.usuario.BuscarMecanicosUseCase;
import com.autoflowos.domain.usuario.RoleEnum;
import lombok.RequiredArgsConstructor;

import java.util.List;


@RequiredArgsConstructor
public class BuscarMecanicosUseCaseImpl implements BuscarMecanicosUseCase {

    private final UsuarioGateway usuarioGateway;
    private final UsuarioApplicationMapper usuarioMapper;

    @Override
    public List<UsuarioOutput> execute() {

        return usuarioMapper.toOutput(
                usuarioGateway.findByRole(RoleEnum.MECANICO)
        );
    }
}
