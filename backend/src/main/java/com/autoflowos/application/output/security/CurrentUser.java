package com.autoflowos.application.output.security;

import com.autoflowos.domain.usuario.RoleEnum;

public record CurrentUser(String email, RoleEnum role) {

    public boolean hasRole(RoleEnum expectedRole) {
        return expectedRole.equals(role);
    }
}
