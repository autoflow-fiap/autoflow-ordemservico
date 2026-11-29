package com.autoflowos.application.usecases.veiculo;

import com.autoflowos.application.gateway.VeiculoGateway;
import com.autoflowos.application.input.veiculo.PageInput;
import com.autoflowos.application.input.veiculo.VeiculoFiltro;
import com.autoflowos.application.input.veiculo.VeiculoInput;
import com.autoflowos.application.output.veiculo.PageOutput;
import com.autoflowos.application.output.veiculo.VeiculoOutput;
import com.autoflowos.application.port.in.veiculo.ListarVeiculosUseCase;
import com.autoflowos.application.security.ClienteAutenticadoService;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class ListarVeiculosUseCaseImpl implements ListarVeiculosUseCase {

    private final VeiculoGateway veiculoGateway;
    private final ClienteAutenticadoService clienteAutenticadoService;

    @Override
    public PageOutput<VeiculoOutput> execute(VeiculoInput filtro, PageInput page) {
        Long clienteId = clienteAutenticadoService.getClienteId().orElse(null);

        VeiculoFiltro filtroEfetivo = new VeiculoFiltro(
                filtro.placa(),
                filtro.marca(),
                filtro.modelo(),
                filtro.ano(),
                clienteId);

        return veiculoGateway.findAll(filtroEfetivo, page);
    }
}
