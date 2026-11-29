package com.autoflowos.application.usecases.usuario;

import com.autoflowos.application.gateway.UsuarioGateway;
import com.autoflowos.application.mapper.UsuarioApplicationMapper;
import com.autoflowos.application.output.usuario.UsuarioOutput;
import com.autoflowos.application.port.in.usuario.ListarUsuariosUseCase;
import lombok.RequiredArgsConstructor;

import java.util.List;


@RequiredArgsConstructor
public class ListarUsuariosUseCaseImpl implements ListarUsuariosUseCase {

    private final UsuarioGateway usuarioGateway;
    private final UsuarioApplicationMapper usuarioMapper;

    @Override
    public List<UsuarioOutput> execute() {

        return usuarioMapper.toOutput(
                usuarioGateway.findAll()
        );
    }
}
