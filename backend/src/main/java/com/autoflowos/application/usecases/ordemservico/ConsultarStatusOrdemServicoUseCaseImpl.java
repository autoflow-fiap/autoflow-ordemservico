package com.autoflowos.application.usecases.ordemservico;

import com.autoflowos.application.exception.ApplicationException;
import com.autoflowos.application.gateway.CurrentUserGateway;
import com.autoflowos.application.gateway.OrdemServicoGateway;
import com.autoflowos.application.gateway.VeiculoClienteGateway;
import com.autoflowos.application.output.ordemservico.StatusOrdemServicoOutput;
import com.autoflowos.application.port.in.ordemservico.ConsultarStatusOrdemServicoUseCase;
import com.autoflowos.domain.ordemservico.OrdemServico;
import com.autoflowos.domain.usuario.RoleEnum;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ConsultarStatusOrdemServicoUseCaseImpl implements ConsultarStatusOrdemServicoUseCase {

    private final OrdemServicoGateway ordemServicoGateway;
    private final CurrentUserGateway currentUserGateway;
    private final VeiculoClienteGateway clienteGateway;

    @Override
        public StatusOrdemServicoOutput execute(String numeroOs, String emailUsuarioAutenticado) {
        OrdemServico ordemServico = ordemServicoGateway.findByNumeroOs(numeroOs)
                .orElseThrow(() -> ApplicationException.notFound(
                        "Ordem de serviço não encontrada."
                ));

        var currentUser = currentUserGateway.getCurrentUser()
                .orElseThrow(() -> ApplicationException.unauthorized(
                        "Usuário não autenticado"
                ));

        if (RoleEnum.CLIENTE.equals(currentUser.role())) {
            validarTitularidade(ordemServico, emailUsuarioAutenticado);
        }

        return new StatusOrdemServicoOutput(
                ordemServico.getNumeroOs(),
                ordemServico.getStatus(),
                ordemServico.getUltimaAtualizacao());
    }

        private void validarTitularidade(OrdemServico ordemServico, String email) {
                Long clienteId = clienteGateway.findIdByUsuarioEmail(email)
                .orElseThrow(() -> ApplicationException.forbidden(
                        "Você não tem permissão para acessar esta ordem de serviço."
                ));

        if (!clienteId.equals(ordemServico.getClienteId())) {
            throw ApplicationException.forbidden(
                    "Você não tem permissão para acessar esta ordem de serviço."
            );
        }
    }
}
