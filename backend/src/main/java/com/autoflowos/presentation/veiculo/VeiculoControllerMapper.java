package com.autoflowos.presentation.veiculo;

import com.autoflowos.application.input.veiculo.CadastrarVeiculoCommand;
import com.autoflowos.application.input.veiculo.VeiculoInput;
import com.autoflowos.application.output.veiculo.VeiculoClienteOutput;
import com.autoflowos.application.output.veiculo.VeiculoOutput;
import com.autoflowos.presentation.cliente.response.ClienteVeiculoResponse;
import com.autoflowos.presentation.veiculo.request.VeiculoRequest;
import com.autoflowos.presentation.veiculo.request.VeiculoUpdateRequest;
import com.autoflowos.presentation.veiculo.response.VeiculoResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface VeiculoControllerMapper {

    CadastrarVeiculoCommand toInput(VeiculoRequest request);

    VeiculoInput toInput(VeiculoUpdateRequest request);

    VeiculoResponse toResponse(VeiculoOutput output);

    ClienteVeiculoResponse toResponse(VeiculoClienteOutput output);
}
