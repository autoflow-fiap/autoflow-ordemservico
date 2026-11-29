package com.autoflowos.presentation.usuario;

import com.autoflowos.application.input.usuario.RegistroInput;
import com.autoflowos.application.output.usuario.UsuarioOutput;
import com.autoflowos.presentation.usuario.request.RegistroRequest;
import com.autoflowos.presentation.usuario.response.UsuarioCadastroResponse;
import com.autoflowos.presentation.usuario.response.UsuarioResponse;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UsuarioControllerMapper {
    RegistroInput toInput(RegistroRequest request);

    UsuarioResponse toResponse(UsuarioOutput output);

    List<UsuarioResponse> toResponse(List<UsuarioOutput> outputs);

    UsuarioCadastroResponse toCadastroResponse(UsuarioOutput output);
}
