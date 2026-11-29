package com.autoflowos.application.gateway;

import com.autoflowos.application.output.orcamento.OrcamentoPublicacao;
import com.autoflowos.domain.orcamento.Orcamento;

public interface OrcamentoPublicacaoGateway {

    String publicar(Long orcamentoId);

    default OrcamentoPublicacao publicarComLinks(Long orcamentoId) {
        return new OrcamentoPublicacao(publicar(orcamentoId), null);
    }

    boolean validarToken(Orcamento orcamento, String token);
}
