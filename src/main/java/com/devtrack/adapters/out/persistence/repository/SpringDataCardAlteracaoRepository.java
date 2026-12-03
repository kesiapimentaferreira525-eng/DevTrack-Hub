package com.devtrack.adapters.out.persistence.repository;

import com.devtrack.adapters.out.persistence.entity.CardAlteracaoJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SpringDataCardAlteracaoRepository extends JpaRepository<CardAlteracaoJpaEntity, Long> {
    List<CardAlteracaoJpaEntity> findByCardIdOrderByDataHoraDescIdDesc(Long cardId);
}
