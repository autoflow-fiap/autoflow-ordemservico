package com.autoflowos.application.input.usuario;

import com.autoflowos.domain.usuario.RoleEnum;

public record RegistroInput(
        String nome,
        String email,
        String cpfCnpj,
        String telefone,
        String senha,
        RoleEnum role
) {

    public RegistroInput {
        if (role == null) {
            role = RoleEnum.CLIENTE;
        }
    }
}
