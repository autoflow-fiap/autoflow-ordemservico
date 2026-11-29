package com.autoflowos.application.port.in.ordemservico;

import com.autoflowos.application.output.ordemservico.FinalizarDiagnosticoOutput;

public interface FinalizarDiagnosticoUseCase {
    FinalizarDiagnosticoOutput execute(String numeroOs, String emailUsuarioLogado);
}
