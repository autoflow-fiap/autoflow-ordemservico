package com.autoflowos.application.usecases.orcamento;

import com.autoflowos.application.exception.ApplicationException;
import com.autoflowos.application.gateway.OrcamentoGateway;
import com.autoflowos.application.gateway.UsuarioGateway;
import com.autoflowos.application.input.orcamento.OrcamentoFiltro;
import com.autoflowos.application.port.in.orcamento.ConsultarOrcamentosUseCase;
import com.autoflowos.domain.orcamento.Orcamento;
import com.autoflowos.domain.usuario.RoleEnum;
import lombok.RequiredArgsConstructor;

import java.util.List;


@RequiredArgsConstructor
public class ConsultarOrcamentosUseCaseImpl implements ConsultarOrcamentosUseCase {
    private final OrcamentoGateway orcamentoGateway;
    private final UsuarioGateway usuarioGateway;

    @Override
    public List<Orcamento> execute(String emailUsuario, OrcamentoFiltro filtro) {
        var usuario = usuarioGateway.findByEmail(emailUsuario)
                .orElseThrow(() -> ApplicationException.notFound("Usuário autenticado não encontrado"));
        OrcamentoFiltro filtroEfetivo = normalizar(filtro);
        if (usuario.getRole() == RoleEnum.CLIENTE) {
            if (filtroEfetivo.clienteEmail() != null && !filtroEfetivo.clienteEmail().isBlank()
                    && !filtroEfetivo.clienteEmail().equalsIgnoreCase(usuario.getEmail())) {
                throw ApplicationException.forbidden();
            }
            filtroEfetivo = new OrcamentoFiltro(filtroEfetivo.status(), filtroEfetivo.numeroOs(),
                    filtroEfetivo.placa(), usuario.getEmail(), filtroEfetivo.clienteDocumento(), filtroEfetivo.tipo());
        }
        return orcamentoGateway.findAll(filtroEfetivo);
    }

    private OrcamentoFiltro normalizar(OrcamentoFiltro filtro) {
        return filtro != null ? filtro : new OrcamentoFiltro(null, null, null, null, null, null);
    }
}
