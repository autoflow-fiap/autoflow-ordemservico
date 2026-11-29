package com.autoflowos.presentation.cliente.response;

import com.autoflowos.domain.cliente.ClienteStatus;
import com.autoflowos.presentation.veiculo.response.VeiculoClienteResponse;

import java.util.List;

public record ClienteResponse(
        Long id,
        String nome,
        String cpfCnpj,
        String telefone,
        String email,
        ClienteStatus status,
        List<VeiculoClienteResponse> veiculos) {
}
