package com.devtrack.adapters.in.web.mapper;

import com.devtrack.adapters.in.web.dto.*;
import com.devtrack.application.ports.in.AtualizarCardUseCase.AtualizarCardCommand;
import com.devtrack.application.ports.in.BuscarCardsUseCase.CardComHistorico;
import com.devtrack.domain.model.Card;
import com.devtrack.domain.model.CardAlteracao;
import org.springframework.stereotype.Component;

@Component
public class CardWebMapper {
    public CardResponse toResponse(Card c) {
        return new CardResponse(c.getId(), c.getCodigoCard(), c.getTitulo(), c.getResponsavel(), c.getStatus(),
                c.getAmbienteAtual(), c.getLinkPr(), c.getVersaoSnapshot(), c.getDataCriacao(), c.getUltimaAtualizacao());
    }

    public HistoricoResponse toResponse(CardAlteracao a) {
        return new HistoricoResponse(a.getId(), a.getTipoEvento(), a.getAutor(), a.getDescricao(), a.getDataHora());
    }

    public CardDetalheResponse toDetalhe(CardComHistorico ch) {
        return new CardDetalheResponse(toResponse(ch.card()), ch.historico().stream().map(this::toResponse).toList());
    }

    public AtualizarCardCommand toCommand(CardUpdateRequest r) {
        return new AtualizarCardCommand(r.linkPr(), r.versaoSnapshot(), r.ambienteAtual(), r.status(),
                r.observacao(), r.autor().trim());
    }
}
