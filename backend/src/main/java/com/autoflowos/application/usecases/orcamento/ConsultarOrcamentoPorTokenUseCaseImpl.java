package com.autoflowos.application.usecases.orcamento;

import com.autoflowos.application.exception.ApplicationException;
import com.autoflowos.application.gateway.OrcamentoGateway;
import com.autoflowos.application.gateway.OrcamentoPublicacaoGateway;
import com.autoflowos.application.port.in.orcamento.ConsultarOrcamentoPorTokenUseCase;
import com.autoflowos.domain.orcamento.Orcamento;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class ConsultarOrcamentoPorTokenUseCaseImpl implements ConsultarOrcamentoPorTokenUseCase {
    private final OrcamentoGateway orcamentoGateway;
    private final OrcamentoPublicacaoGateway publicacaoGateway;

    @Override
    public Orcamento execute(Long id, String token) {
        Orcamento orcamento = orcamentoGateway.findById(id)
                .orElseThrow(() -> ApplicationException.notFound("Orçamento não encontrado"));
        if (!publicacaoGateway.validarToken(orcamento, token)) {
            throw ApplicationException.unauthorized("Token invalido");
        }
        return orcamento;
    }
}
