package com.autoflowos.infrastructure.persistence.adapters;

import com.autoflowos.application.gateway.NumeroOrdemServicoGateway;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class NumeroOrdemServicoGeneratorAdapter implements NumeroOrdemServicoGateway {

    @Override
    public String gerar() {
        return "OS-" + UUID.randomUUID();
    }
}
