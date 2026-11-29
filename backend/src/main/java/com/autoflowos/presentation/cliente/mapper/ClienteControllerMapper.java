package com.autoflowos.presentation.cliente.mapper;

import com.autoflowos.application.input.cliente.ClienteInput;
import com.autoflowos.application.input.cliente.ClienteStatusInput;
import com.autoflowos.application.output.cliente.ClienteOutput;
import com.autoflowos.application.output.cliente.ClienteVeiculoOutput;
import com.autoflowos.presentation.cliente.request.ClienteRequest;
import com.autoflowos.presentation.cliente.request.ClienteStatusRequest;
import com.autoflowos.presentation.cliente.response.ClienteResponse;
import com.autoflowos.presentation.veiculo.response.VeiculoClienteResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ClienteControllerMapper {

    @Mapping(target = "usuarioId", ignore = true)
    @Mapping(target = "status", expression = "java(com.autoflowos.domain.cliente.ClienteStatus.ATIVO)")
    ClienteInput toInput(ClienteRequest request);

    ClienteStatusInput toStatusInput(ClienteStatusRequest request);

    ClienteResponse toResponse(ClienteOutput output);

    VeiculoClienteResponse toResponse(ClienteVeiculoOutput output);
}
