package com.devtrack.application.service;

import com.devtrack.application.ports.in.ExcluirCardUseCase;
import com.devtrack.application.ports.out.CardRepositoryPort;
import com.devtrack.domain.exception.CardNaoEncontradoException;

public class ExcluirCardService implements ExcluirCardUseCase {
    private final CardRepositoryPort cardRepository;

    public ExcluirCardService(CardRepositoryPort cardRepository) {
        this.cardRepository = cardRepository;
    }

    @Override
    public void excluir(Long id) {
        if (cardRepository.buscarPorId(id).isEmpty()) {
            throw new CardNaoEncontradoException(id);
        }
        cardRepository.excluirPorId(id);
    }
}
