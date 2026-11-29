package com.autoflowos.presentation.pecainsumo;

import com.autoflowos.application.input.pecainsumo.PecaInsumoInput;
import com.autoflowos.application.output.pecainsumo.PecaInsumoOutput;
import com.autoflowos.presentation.pecainsumo.request.PecaInsumoRequest;
import com.autoflowos.presentation.pecainsumo.response.PecaInsumoResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PecaInsumoControllerMapper {
    PecaInsumoInput toInput(PecaInsumoRequest request);

    PecaInsumoResponse toResponse(PecaInsumoOutput output);
}
