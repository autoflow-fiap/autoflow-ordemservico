package com.autoflowos.application.input.ordemservico;

import com.autoflowos.application.input.veiculo.VeiculoInput;

import java.util.List;

public record CriarOrdemServicoCommand(
        String cpfCnpj,
        VeiculoInput veiculo,
        List<Long> servicoIds) {
}
