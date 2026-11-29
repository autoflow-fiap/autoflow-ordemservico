package com.autoflowos.application.port.in.ordemservico;

import com.autoflowos.domain.ordemservico.ItemNecessario;
import com.autoflowos.domain.ordemservico.OrdemServico;

import java.util.List;

public interface RegistrarItensNecessariosUseCase {
    OrdemServico execute(
            String numeroOs,
            Long servicoId,
            String emailUsuarioLogado,
            List<ItemNecessario> itensNecessarios);
}
