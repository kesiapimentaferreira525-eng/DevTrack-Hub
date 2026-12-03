package com.devtrack.application.service;

import com.devtrack.application.ports.in.AtualizarCardUseCase;
import com.devtrack.application.ports.out.CardAlteracaoRepositoryPort;
import com.devtrack.application.ports.out.CardRepositoryPort;
import com.devtrack.domain.exception.CardNaoEncontradoException;
import com.devtrack.domain.model.Card;
import com.devtrack.domain.model.CardAlteracao;

import java.util.List;

public class AtualizarCardService implements AtualizarCardUseCase {
    private final CardRepositoryPort cardRepository;
    private final CardAlteracaoRepositoryPort alteracaoRepository;

    public AtualizarCardService(CardRepositoryPort cardRepository, CardAlteracaoRepositoryPort alteracaoRepository) {
        this.cardRepository = cardRepository;
        this.alteracaoRepository = alteracaoRepository;
    }

    @Override
    public Card atualizar(Long id, AtualizarCardCommand c) {
        Card card = cardRepository.buscarPorId(id).orElseThrow(() -> new CardNaoEncontradoException(id));
        List<CardAlteracao> eventos = card.atualizar(c.linkPr(), c.versaoSnapshot(), c.ambienteAtual(),
                c.status(), c.observacao(), c.autor());
        Card salvo = cardRepository.salvar(card);
        eventos.forEach(alteracaoRepository::salvar);
        return salvo;
    }
}
