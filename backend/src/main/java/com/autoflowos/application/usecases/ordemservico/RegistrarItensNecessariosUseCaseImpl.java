package com.autoflowos.application.usecases.ordemservico;

import com.autoflowos.application.exception.ApplicationException;
import com.autoflowos.application.gateway.OrdemServicoGateway;
import com.autoflowos.application.gateway.UsuarioGateway;
import com.autoflowos.application.policy.OrdemServicoAccessPolicy;
import com.autoflowos.application.port.in.ordemservico.RegistrarItensNecessariosUseCase;
import com.autoflowos.application.port.in.pecainsumo.ConsultarDisponibilidadeEstoqueUseCase;
import com.autoflowos.application.transaction.TransactionalUseCase;
import com.autoflowos.domain.ordemservico.ItemNecessario;
import com.autoflowos.domain.ordemservico.OrdemServico;
import com.autoflowos.domain.ordemservico.ServicoSolicitado;
import com.autoflowos.domain.ordemservico.StatusOrdemServico;
import com.autoflowos.domain.usuario.RoleEnum;
import com.autoflowos.domain.usuario.Usuario;
import lombok.RequiredArgsConstructor;

import java.util.List;


@RequiredArgsConstructor
public class RegistrarItensNecessariosUseCaseImpl implements RegistrarItensNecessariosUseCase {
    private final OrdemServicoGateway ordemServicoGateway;
    private final UsuarioGateway usuarioGateway;
    private final OrdemServicoAccessPolicy accessPolicy;
    private final ConsultarDisponibilidadeEstoqueUseCase disponibilidadeEstoque;

    @TransactionalUseCase
    @Override
    public OrdemServico execute(String numeroOs, Long servicoId, String emailUsuarioLogado,
                                List<ItemNecessario> itensNecessarios) {
        OrdemServico ordemServico = ordemServicoGateway.findByNumeroOs(numeroOs)
                .orElseThrow(() -> ApplicationException.notFound("Ordem de serviço não encontrada."));
        Usuario usuario = usuarioGateway.findByEmail(emailUsuarioLogado)
                .orElseThrow(() -> ApplicationException.notFound("Usuário autenticado não encontrado."));
        if (!RoleEnum.ADMIN.equals(usuario.getRole())) {
            accessPolicy.validarPodeAlterarDiagnostico(ordemServico, usuario);
        }
        ServicoSolicitado servico = ordemServico.buscarServicoSolicitado(servicoId);
        if (!StatusOrdemServico.EM_DIAGNOSTICO.equals(ordemServico.getStatus())) {
            throw ApplicationException.badRequest(
                    "Só é possível incluir peças e insumos enquanto o serviço está em diagnóstico.");
        }
        servico.registrarItensNecessarios(disponibilidadeEstoque.execute(itensNecessarios));
        return ordemServicoGateway.save(ordemServico);
    }
}
