package com.autoflowos.application.gateway;

import com.autoflowos.application.input.servico.PageInput;
import com.autoflowos.application.output.servico.PageOutput;
import com.autoflowos.domain.servico.Servico;

import java.util.Optional;

public interface ServicoGateway {

    Servico save(Servico servico);

    Servico update(Servico servico);

    Optional<Servico> findById(Long id);

    boolean existsByNomeIgnoreCase(String nome);

    PageOutput<Servico> findAllByAtivoTrue(PageInput page);

    void inativar(Long id);

}
