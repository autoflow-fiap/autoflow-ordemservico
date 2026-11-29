package com.autoflowos.application.gateway;

import com.autoflowos.domain.cliente.ClienteStatus;
import com.autoflowos.domain.usuario.Usuario;

public interface UserAuthGateway {

    void save(Usuario usuario);

    void save(Usuario usuario, ClienteStatus clienteStatus);

    void save(Usuario usuario, ClienteStatus clienteStatus, String previousCpfCnpj);

    void delete(Usuario usuario);
}
