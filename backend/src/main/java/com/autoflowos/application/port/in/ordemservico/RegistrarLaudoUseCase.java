package com.autoflowos.application.port.in.ordemservico;

import com.autoflowos.domain.ordemservico.OrdemServico;

public interface RegistrarLaudoUseCase {
    OrdemServico execute(String numeroOs, String emailUsuarioLogado, String laudo);
}
