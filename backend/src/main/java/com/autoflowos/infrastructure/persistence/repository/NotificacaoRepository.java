package com.autoflowos.infrastructure.persistence.repository;

import com.autoflowos.infrastructure.persistence.entity.notificacao.NotificacaoPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificacaoRepository extends JpaRepository<NotificacaoPersistenceEntity, Long> {
}
