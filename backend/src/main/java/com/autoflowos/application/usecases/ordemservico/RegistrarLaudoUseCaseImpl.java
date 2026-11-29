package com.autoflowos.application.usecases.ordemservico;

import com.autoflowos.application.exception.ApplicationException;
import com.autoflowos.application.gateway.OrdemServicoGateway;
import com.autoflowos.application.gateway.UsuarioGateway;
import com.autoflowos.application.policy.OrdemServicoAccessPolicy;
import com.autoflowos.application.port.in.ordemservico.RegistrarLaudoUseCase;
import com.autoflowos.application.transaction.TransactionalUseCase;
import com.autoflowos.domain.ordemservico.OrdemServico;
import com.autoflowos.domain.usuario.Usuario;
import lombok.RequiredArgsConstructor;

import java.time.Clock;
import java.time.LocalDateTime;


@RequiredArgsConstructor
public class RegistrarLaudoUseCaseImpl implements RegistrarLaudoUseCase {
    private final OrdemServicoGateway ordemServicoGateway;
    private final UsuarioGateway usuarioGateway;
    private final OrdemServicoAccessPolicy accessPolicy;
    private final Clock clock;

    @TransactionalUseCase
    @Override
    public OrdemServico execute(String numeroOs, String emailUsuarioLogado, String laudo) {
        OrdemServico ordemServico = ordemServicoGateway.findByNumeroOs(numeroOs)
                .orElseThrow(() -> ApplicationException.notFound("Ordem de serviço não encontrada."));
        Usuario usuario = usuarioGateway.findByEmail(emailUsuarioLogado)
                .orElseThrow(() -> ApplicationException.notFound("Usuário autenticado não encontrado."));
        accessPolicy.validarPodeAlterarDiagnostico(ordemServico, usuario);
        ordemServico.registrarLaudo(laudo, LocalDateTime.now(clock));
        return ordemServicoGateway.save(ordemServico);
    }
}
