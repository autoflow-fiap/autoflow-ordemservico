package com.autoflowos.application.port.in.ordemservico;

import com.autoflowos.domain.ordemservico.OrdemServico;

public interface IniciarDiagnosticoUseCase {
    OrdemServico execute(String numeroOs, String emailUsuarioLogado);
}
