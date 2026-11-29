package com.autoflowos.application.usecases.ordemservico.reparoadicional;

import com.autoflowos.application.gateway.OrcamentoPublicacaoGateway;
import com.autoflowos.application.output.orcamento.OrcamentoPublicacao;
import org.springframework.stereotype.Service;

@Service
public class PublicarOrcamentoReparoAdicionalService {

    private final OrcamentoPublicacaoGateway gateway;

    public PublicarOrcamentoReparoAdicionalService(OrcamentoPublicacaoGateway gateway) {
        this.gateway = gateway;
    }

    public OrcamentoPublicacao publicar(Long orcamentoId) {
        return gateway.publicarComLinks(orcamentoId);
    }
}
