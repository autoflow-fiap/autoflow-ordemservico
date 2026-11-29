package com.autoflowos.application.mapper;

import com.autoflowos.application.output.usuario.UsuarioOutput;
import com.autoflowos.domain.usuario.Usuario;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper
public interface UsuarioApplicationMapper {
    List<UsuarioOutput> toOutput(List<Usuario> usuarios);

    UsuarioOutput toOutput(Usuario usuario);
}
