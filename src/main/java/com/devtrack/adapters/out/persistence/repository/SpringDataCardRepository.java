package com.devtrack.adapters.out.persistence.repository;

import com.devtrack.adapters.out.persistence.entity.CardJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface SpringDataCardRepository extends JpaRepository<CardJpaEntity, Long>, JpaSpecificationExecutor<CardJpaEntity> {
    boolean existsByCodigoCardIgnoreCase(String codigoCard);
}
