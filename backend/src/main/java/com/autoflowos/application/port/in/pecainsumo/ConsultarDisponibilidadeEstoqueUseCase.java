package com.autoflowos.application.port.in.pecainsumo;

import com.autoflowos.domain.ordemservico.ItemNecessario;

import java.util.List;

public interface ConsultarDisponibilidadeEstoqueUseCase {
    List<ItemNecessario> execute(List<ItemNecessario> itensNecessarios);
}
