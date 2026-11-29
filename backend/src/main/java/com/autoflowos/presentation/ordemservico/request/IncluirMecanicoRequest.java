package com.autoflowos.presentation.ordemservico.request;

public record IncluirMecanicoRequest(
        Long mecanicoId,
        String mecanicoEmail
) {
}
