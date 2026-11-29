package com.autoflowos.application.port.in.pecainsumo;

import com.autoflowos.application.input.PageQuery;
import com.autoflowos.application.output.PageResult;
import com.autoflowos.application.output.pecainsumo.PecaInsumoOutput;
import com.autoflowos.domain.pecainsumo.CategoriaPecaInsumo;

public interface ListarPecaInsumoPaginadoUseCase {
    PageResult<PecaInsumoOutput> execute(PageQuery pageQuery, String nome, CategoriaPecaInsumo tipo);
}
