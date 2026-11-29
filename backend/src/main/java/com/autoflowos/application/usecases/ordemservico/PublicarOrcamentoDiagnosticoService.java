package com.autoflowos.application.usecases.ordemservico;

import com.autoflowos.application.gateway.OrcamentoPublicacaoGateway;
import com.autoflowos.application.output.orcamento.OrcamentoPublicacao;
import org.springframework.stereotype.Service;

@Service
public class PublicarOrcamentoDiagnosticoService {

    private final OrcamentoPublicacaoGateway publicacaoGateway;

    public PublicarOrcamentoDiagnosticoService(OrcamentoPublicacaoGateway publicacaoGateway) {
        this.publicacaoGateway = publicacaoGateway;
    }

    public OrcamentoPublicacao publicar(Long orcamentoId) {
        return publicacaoGateway.publicarComLinks(orcamentoId);
    }
}
