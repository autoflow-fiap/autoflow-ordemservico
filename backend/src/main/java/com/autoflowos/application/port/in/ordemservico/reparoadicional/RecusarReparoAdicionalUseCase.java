package com.autoflowos.application.port.in.ordemservico.reparoadicional;

import com.autoflowos.domain.ordemservico.reparoadicional.ReparoAdicional;

public interface RecusarReparoAdicionalUseCase {
    ReparoAdicional execute(Long reparoAdicionalId, String motivo);
}
