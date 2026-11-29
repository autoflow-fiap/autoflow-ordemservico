package com.autoflowos.application.gateway;

import com.autoflowos.application.input.veiculo.CadastrarVeiculoCommand;
import com.autoflowos.application.input.veiculo.PageInput;
import com.autoflowos.application.input.veiculo.VeiculoFiltro;
import com.autoflowos.application.input.veiculo.VeiculoInput;
import com.autoflowos.application.output.veiculo.PageOutput;
import com.autoflowos.application.output.veiculo.VeiculoOutput;

import java.util.Optional;

public interface VeiculoGateway {

    VeiculoOutput save(CadastrarVeiculoCommand input, Long clienteId);

    VeiculoOutput update(Long id, VeiculoInput input);

    Optional<VeiculoOutput> findById(Long id);

    Optional<VeiculoOutput> findByPlaca(String placa);

    boolean existsByPlaca(String placa);

    PageOutput<VeiculoOutput> findAll(VeiculoFiltro filtro, PageInput page);

    boolean existsById(Long id);

    void deleteById(Long id);
}
