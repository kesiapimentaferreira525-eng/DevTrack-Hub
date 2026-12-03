package com.devtrack.application.service;

import com.devtrack.application.ports.in.HomologarCardUseCase;
import com.devtrack.application.ports.out.CardAlteracaoRepositoryPort;
import com.devtrack.application.ports.out.CardRepositoryPort;
import com.devtrack.domain.exception.CardNaoEncontradoException;
import com.devtrack.domain.model.Card;

public class HomologarCardService implements HomologarCardUseCase {
    private final CardRepositoryPort cardRepository;
    private final CardAlteracaoRepositoryPort alteracaoRepository;

    public HomologarCardService(CardRepositoryPort cardRepository, CardAlteracaoRepositoryPort alteracaoRepository) {
        this.cardRepository = cardRepository;
        this.alteracaoRepository = alteracaoRepository;
    }

    @Override
    public Card homologar(Long id, String autor) {
        Card card = cardRepository.buscarPorId(id).orElseThrow(() -> new CardNaoEncontradoException(id));
        var evento = card.homologar(autor);
        Card salvo = cardRepository.salvar(card);
        alteracaoRepository.salvar(evento);
        return salvo;
    }
}
