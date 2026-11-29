package com.autoflowos.application.usecases.ordemservico;

import com.autoflowos.application.exception.ApplicationException;
import com.autoflowos.application.gateway.OrdemServicoGateway;
import com.autoflowos.application.gateway.ServicoGateway;
import com.autoflowos.application.gateway.UsuarioGateway;
import com.autoflowos.application.mapper.ServicoApplicationMapper;
import com.autoflowos.application.output.servico.ServicoOutput;
import com.autoflowos.application.policy.OrdemServicoAccessPolicy;
import com.autoflowos.application.port.in.ordemservico.IncluirServicosUseCase;
import com.autoflowos.application.transaction.TransactionalUseCase;
import com.autoflowos.domain.ordemservico.OrdemServico;
import com.autoflowos.domain.ordemservico.ServicoSolicitado;
import com.autoflowos.domain.ordemservico.StatusOrdemServico;
import com.autoflowos.domain.ordemservico.StatusServicoOs;
import com.autoflowos.domain.usuario.RoleEnum;
import com.autoflowos.domain.usuario.Usuario;
import lombok.RequiredArgsConstructor;

import java.util.List;


@RequiredArgsConstructor
public class IncluirServicosUseCaseImpl implements IncluirServicosUseCase {
    private final OrdemServicoGateway ordemServicoGateway;
    private final ServicoGateway servicoGateway;
    private final UsuarioGateway usuarioGateway;
    private final OrdemServicoAccessPolicy accessPolicy;

    @TransactionalUseCase
    @Override
    public OrdemServico execute(String numeroOs, List<ServicoSolicitado> servicos,
                                      String emailUsuarioLogado) {
        OrdemServico os = ordemServicoGateway.findByNumeroOs(numeroOs)
                .orElseThrow(() -> ApplicationException.notFound("Ordem de serviço não encontrada."));
        if (StatusOrdemServico.EM_DIAGNOSTICO.equals(os.getStatus())) {
            Usuario usuario = usuarioGateway.findByEmail(emailUsuarioLogado)
                    .orElseThrow(() -> ApplicationException.notFound("Usuário autenticado não encontrado."));
            if (!RoleEnum.ADMIN.equals(usuario.getRole())) accessPolicy.validarPodeAlterarDiagnostico(os, usuario);
        }
        if (servicos == null || servicos.isEmpty()) {
            throw new IllegalArgumentException("A ordem de servico deve ter ao menos um servico solicitado.");
        }
        List<ServicoSolicitado> preenchidos = servicos.stream().map(servico -> {
            ServicoOutput catalogo = servicoGateway.findById(servico.getServicoId())
                    .map(ServicoApplicationMapper::toOutput)
                    .orElseThrow(() -> ApplicationException.notFound(
                            "Serviço não encontrado com o ID: " + servico.getServicoId()));
            ServicoSolicitado resultado = new ServicoSolicitado();
            resultado.setServicoId(catalogo.getId());
            resultado.setNome(catalogo.getNome());
            resultado.setValor(catalogo.getValor());
            resultado.setStatus(StatusServicoOs.AGUARDANDO);
            return resultado;
        }).toList();
        os.adicionarServicosSolicitados(preenchidos);
        return ordemServicoGateway.save(os);
    }
}
