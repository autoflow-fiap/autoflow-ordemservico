package com.autoflowos.presentation.usuario.response;

import com.autoflowos.domain.usuario.RoleEnum;


public record UsuarioResponse(Long id,
                              String nome,
                              String email,
                              RoleEnum role) {
}
