package com.devtrack.application.service;

import com.devtrack.application.ports.in.CadastrarCardUseCase;
import com.devtrack.application.ports.out.CardAlteracaoRepositoryPort;
import com.devtrack.application.ports.out.CardRepositoryPort;
import com.devtrack.domain.enums.TipoEvento;
import com.devtrack.domain.exception.CodigoCardDuplicadoException;
import com.devtrack.domain.model.Card;
import com.devtrack.domain.model.CardAlteracao;

public class CadastrarCardService implements CadastrarCardUseCase {
    private final CardRepositoryPort cardRepository;
    private final CardAlteracaoRepositoryPort alteracaoRepository;

    public CadastrarCardService(CardRepositoryPort cardRepository, CardAlteracaoRepositoryPort alteracaoRepository) {
        this.cardRepository = cardRepository;
        this.alteracaoRepository = alteracaoRepository;
    }

    @Override
    public Card cadastrar(String codigoCard, String titulo, String responsavel) {
        if (cardRepository.existePorCodigo(codigoCard.trim())) {
            throw new CodigoCardDuplicadoException(codigoCard.trim());
        }
        Card salvo = cardRepository.salvar(Card.novo(codigoCard, titulo, responsavel));
        alteracaoRepository.salvar(CardAlteracao.novo(salvo.getId(), TipoEvento.CRIACAO, salvo.getResponsavel(),
                "Card criado em LOCAL com status EM_DESENVOLVIMENTO"));
        return salvo;
    }
}
