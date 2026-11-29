package com.autoflowos.application.input.pecainsumo;

import com.autoflowos.domain.pecainsumo.CategoriaPecaInsumo;

import java.math.BigDecimal;

public record PecaInsumoInput(
        String nome,
        BigDecimal valor,
        int quantidade,
        CategoriaPecaInsumo tipo
) {
}
