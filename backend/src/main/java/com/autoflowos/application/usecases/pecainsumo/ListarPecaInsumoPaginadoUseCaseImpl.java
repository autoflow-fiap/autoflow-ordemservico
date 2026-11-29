package com.autoflowos.application.usecases.pecainsumo;

import com.autoflowos.application.gateway.PecaInsumoGateway;
import com.autoflowos.application.input.PageQuery;
import com.autoflowos.application.input.pecainsumo.PecaInsumoFiltro;
import com.autoflowos.application.output.PageResult;
import com.autoflowos.application.output.pecainsumo.PecaInsumoOutput;
import com.autoflowos.application.port.in.pecainsumo.ListarPecaInsumoPaginadoUseCase;
import com.autoflowos.domain.pecainsumo.CategoriaPecaInsumo;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class ListarPecaInsumoPaginadoUseCaseImpl implements ListarPecaInsumoPaginadoUseCase {

    private final PecaInsumoGateway pecaInsumoGateway;

    @Override
    public PageResult<PecaInsumoOutput> execute(
            PageQuery pageQuery,
            String nome,
            CategoriaPecaInsumo tipo) {
        return pecaInsumoGateway.findAll(new PecaInsumoFiltro(nome, tipo), pageQuery);
    }
}
