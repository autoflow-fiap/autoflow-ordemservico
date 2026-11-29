package com.autoflowos.application.port.in.ordemservico;

import com.autoflowos.domain.ordemservico.OrdemServico;
import com.autoflowos.domain.ordemservico.ServicoSolicitado;

import java.util.List;

public interface IncluirServicosUseCase {
    OrdemServico execute(String numeroOs, List<ServicoSolicitado> servicos, String emailUsuarioLogado);
}
