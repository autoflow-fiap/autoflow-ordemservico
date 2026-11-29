package com.autoflowos.presentation.cliente.request;

import com.autoflowos.domain.cliente.ClienteStatus;
import jakarta.validation.constraints.NotNull;

public record ClienteStatusRequest(
        @NotNull(message = "O status é obrigatório") ClienteStatus status
) {
}
