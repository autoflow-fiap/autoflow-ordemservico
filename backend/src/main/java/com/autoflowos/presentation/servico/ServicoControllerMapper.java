package com.autoflowos.presentation.servico;

import com.autoflowos.application.input.servico.ServicoInput;
import com.autoflowos.application.output.servico.ServicoOutput;
import com.autoflowos.application.output.servico.TempoMedioServicoMetricaOutput;
import com.autoflowos.presentation.servico.request.ServicoRequest;
import com.autoflowos.presentation.servico.response.ServicoResponse;
import com.autoflowos.presentation.servico.response.TempoMedioServicoResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ServicoControllerMapper {

    ServicoInput toInput(ServicoRequest request);

    ServicoResponse toResponse(ServicoOutput output);

    TempoMedioServicoResponse toResponse(TempoMedioServicoMetricaOutput output);
}
