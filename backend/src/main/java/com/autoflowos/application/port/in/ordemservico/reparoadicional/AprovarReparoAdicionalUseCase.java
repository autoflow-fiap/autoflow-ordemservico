package com.autoflowos.application.port.in.ordemservico.reparoadicional;

import com.autoflowos.domain.ordemservico.OrdemServico;

public interface AprovarReparoAdicionalUseCase {
    OrdemServico execute(Long reparoAdicionalId);
}
