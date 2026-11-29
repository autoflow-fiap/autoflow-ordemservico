package com.autoflowos.application.usecases.ordemservico;

import com.autoflowos.application.exception.UsuarioNaoEncontradoException;
import com.autoflowos.application.gateway.OrdemServicoGateway;
import com.autoflowos.application.gateway.UsuarioGateway;
import com.autoflowos.application.input.PageQuery;
import com.autoflowos.application.input.ordemservico.OrdemServicoFiltroInput;
import com.autoflowos.application.output.PageResult;
import com.autoflowos.application.port.in.ordemservico.ListarOrdensServicoUseCase;
import com.autoflowos.domain.ordemservico.OrdemServico;
import com.autoflowos.domain.usuario.RoleEnum;
import com.autoflowos.domain.usuario.Usuario;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class ListarOrdensServicoUseCaseImpl implements ListarOrdensServicoUseCase {

    private final OrdemServicoGateway ordemServicoGateway;
    private final UsuarioGateway usuarioGateway;

    @Override
    public PageResult<OrdemServico> execute(
            OrdemServicoFiltroInput filtro,
            PageQuery pageQuery,
            String emailUsuarioLogado
    ) {
        Usuario usuario = usuarioGateway.findByEmail(emailUsuarioLogado)
                .orElseThrow(UsuarioNaoEncontradoException::new);
        String emailMecanico = RoleEnum.MECANICO.equals(usuario.getRole())
                ? emailUsuarioLogado
                : null;
        return ordemServicoGateway.findAll(filtro, emailMecanico, pageQuery);
    }
}
