package com.devtrack.adapters.out.persistence.mapper;

import com.devtrack.adapters.out.persistence.entity.CardAlteracaoJpaEntity;
import com.devtrack.adapters.out.persistence.entity.CardJpaEntity;
import com.devtrack.domain.model.Card;
import com.devtrack.domain.model.CardAlteracao;
import org.springframework.stereotype.Component;

@Component
public class CardPersistenceMapper {
    public CardJpaEntity toEntity(Card c) {
        CardJpaEntity e = new CardJpaEntity();
        e.setId(c.getId());
        e.setCodigoCard(c.getCodigoCard());
        e.setTitulo(c.getTitulo());
        e.setResponsavel(c.getResponsavel());
        e.setStatus(c.getStatus());
        e.setAmbienteAtual(c.getAmbienteAtual());
        e.setLinkPr(c.getLinkPr());
        e.setVersaoSnapshot(c.getVersaoSnapshot());
        e.setDataCriacao(c.getDataCriacao());
        e.setUltimaAtualizacao(c.getUltimaAtualizacao());
        return e;
    }

    public Card toDomain(CardJpaEntity e) {
        return new Card(e.getId(), e.getCodigoCard(), e.getTitulo(), e.getResponsavel(), e.getStatus(),
                e.getAmbienteAtual(), e.getLinkPr(), e.getVersaoSnapshot(), e.getDataCriacao(), e.getUltimaAtualizacao());
    }

    public CardAlteracaoJpaEntity toEntity(CardAlteracao a) {
        CardAlteracaoJpaEntity e = new CardAlteracaoJpaEntity();
        e.setId(a.getId());
        e.setCardId(a.getCardId());
        e.setTipoEvento(a.getTipoEvento());
        e.setAutor(a.getAutor());
        e.setDescricao(a.getDescricao());
        e.setDataHora(a.getDataHora());
        return e;
    }

    public CardAlteracao toDomain(CardAlteracaoJpaEntity e) {
        return new CardAlteracao(e.getId(), e.getCardId(), e.getTipoEvento(), e.getAutor(), e.getDescricao(), e.getDataHora());
    }
}
