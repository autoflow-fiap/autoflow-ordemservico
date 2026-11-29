package com.autoflowos.application.usecases.ordemservico;

import com.autoflowos.application.gateway.HistoricoStatusOsGateway;
import com.autoflowos.domain.ordemservico.HistoricoStatusOs;
import com.autoflowos.domain.ordemservico.OrdemServico;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class RegistrarHistoricoStatusOsService {

    private final HistoricoStatusOsGateway historicoGateway;
    private final Clock clock;

    public void registrar(OrdemServico ordemServico) {
        historicoGateway.save(HistoricoStatusOs.criar(
                ordemServico.getId(),
                ordemServico.getStatus(),
                StatusOrdemServicoMensagemPolicy.mensagem(ordemServico.getStatus()),
                ordemServico.getNumeroOs(), LocalDateTime.now(clock)));
    }
}
