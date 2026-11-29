package com.autoflowos.application.input.ordemservico.reparoadicional;

public record ItemReparoAdicionalCommand(
        Long pecaInsumoId,
        Integer quantidade
) {
}
