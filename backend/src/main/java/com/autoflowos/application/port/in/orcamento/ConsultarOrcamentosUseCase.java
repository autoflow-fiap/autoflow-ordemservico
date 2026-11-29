package com.autoflowos.application.port.in.orcamento;

import com.autoflowos.application.input.orcamento.OrcamentoFiltro;
import com.autoflowos.domain.orcamento.Orcamento;

import java.util.List;

public interface ConsultarOrcamentosUseCase {
    List<Orcamento> execute(String emailUsuario, OrcamentoFiltro filtro);
}
