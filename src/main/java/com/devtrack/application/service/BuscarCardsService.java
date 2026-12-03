package com.devtrack.application.service;

import com.devtrack.application.ports.in.BuscarCardsUseCase;
import com.devtrack.application.ports.out.CardAlteracaoRepositoryPort;
import com.devtrack.application.ports.out.CardRepositoryPort;
import com.devtrack.domain.enums.Ambiente;
import com.devtrack.domain.exception.CardNaoEncontradoException;
import com.devtrack.domain.model.Card;

import java.util.List;

public class BuscarCardsService implements BuscarCardsUseCase {
    private final CardRepositoryPort cardRepository;
    private final CardAlteracaoRepositoryPort alteracaoRepository;

    public BuscarCardsService(CardRepositoryPort cardRepository, CardAlteracaoRepositoryPort alteracaoRepository) {
        this.cardRepository = cardRepository;
        this.alteracaoRepository = alteracaoRepository;
    }

    @Override
    public List<Card> listarAtivos(String responsavel, Ambiente ambiente, String termo) {
        return cardRepository.listarAtivos(blankToNull(responsavel), ambiente, blankToNull(termo));
    }

    @Override
    public CardComHistorico buscarPorId(Long id) {
        Card card = cardRepository.buscarPorId(id).orElseThrow(() -> new CardNaoEncontradoException(id));
        return new CardComHistorico(card, alteracaoRepository.listarPorCardOrdenadoDesc(id));
    }

    private static String blankToNull(String v) { return v == null || v.isBlank() ? null : v.trim(); }
}
