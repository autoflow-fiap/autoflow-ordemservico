package com.autoflowos.application.port.in.ordemservico;

import com.autoflowos.application.input.PageQuery;
import com.autoflowos.application.input.ordemservico.OrdemServicoFiltroInput;
import com.autoflowos.application.output.PageResult;
import com.autoflowos.domain.ordemservico.OrdemServico;

public interface ListarOrdensServicoUseCase {
    PageResult<OrdemServico> execute(
            OrdemServicoFiltroInput filtro,
            PageQuery pageQuery,
            String emailUsuarioLogado);
}
