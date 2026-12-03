package com.devtrack.application.ports.out;

import com.devtrack.domain.model.CardAlteracao;

import java.util.List;

public interface CardAlteracaoRepositoryPort {
    CardAlteracao salvar(CardAlteracao alteracao);
    List<CardAlteracao> listarPorCardOrdenadoDesc(Long cardId);
}
