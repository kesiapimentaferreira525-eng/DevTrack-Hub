package com.devtrack.application.ports.in;

import com.devtrack.domain.enums.Ambiente;
import com.devtrack.domain.model.Card;
import com.devtrack.domain.model.CardAlteracao;

import java.util.List;

public interface BuscarCardsUseCase {
    List<Card> listarAtivos(String responsavel, Ambiente ambiente, String termo);

    CardComHistorico buscarPorId(Long id);

    record CardComHistorico(Card card, List<CardAlteracao> historico) {}
}
