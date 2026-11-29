package com.autoflowos.presentation.pecainsumo.response;

import com.autoflowos.domain.pecainsumo.CategoriaPecaInsumo;

import java.math.BigDecimal;

public record PecaInsumoResponse(
        Long id,
        String nome,
        BigDecimal valor,
        int quantidade,
        CategoriaPecaInsumo tipo) {
}
