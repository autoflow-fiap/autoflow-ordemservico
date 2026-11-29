package com.autoflowos.application.gateway;

import com.autoflowos.application.output.security.CurrentUser;

import java.util.Optional;

public interface CurrentUserGateway {

    Optional<CurrentUser> getCurrentUser();
}
