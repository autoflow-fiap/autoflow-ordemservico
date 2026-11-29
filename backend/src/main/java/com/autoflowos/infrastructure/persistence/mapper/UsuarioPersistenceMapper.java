package com.autoflowos.infrastructure.persistence.mapper;

import com.autoflowos.domain.usuario.Usuario;
import com.autoflowos.infrastructure.persistence.entity.usuario.UsuarioEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UsuarioPersistenceMapper {

    Usuario toDomain(UsuarioEntity entity);

    UsuarioEntity toEntity(Usuario usuario);
}
