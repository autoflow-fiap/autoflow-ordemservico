package com.autoflowos.domain.ordemservico;

public record SituacaoEstoque(
        Integer quantidadeDisponivel,
        MotivoPendenciaItem motivoPendencia
) {
}