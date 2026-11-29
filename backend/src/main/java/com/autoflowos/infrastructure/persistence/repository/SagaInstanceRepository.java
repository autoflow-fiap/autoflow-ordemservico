package com.autoflowos.infrastructure.persistence.repository;

import com.autoflowos.infrastructure.persistence.entity.SagaInstanceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SagaInstanceRepository extends JpaRepository<SagaInstanceEntity, UUID> {
}
