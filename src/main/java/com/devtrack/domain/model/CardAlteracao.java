package com.devtrack.domain.model;

import com.devtrack.domain.enums.TipoEvento;

import java.time.LocalDateTime;

public class CardAlteracao {
    private Long id;
    private Long cardId;
    private TipoEvento tipoEvento;
    private String autor;
    private String descricao;
    private LocalDateTime dataHora;

    public CardAlteracao(Long id, Long cardId, TipoEvento tipoEvento, String autor, String descricao, LocalDateTime dataHora) {
        this.id = id;
        this.cardId = cardId;
        this.tipoEvento = tipoEvento;
        this.autor = autor;
        this.descricao = descricao;
        this.dataHora = dataHora;
    }

    public static CardAlteracao novo(Long cardId, TipoEvento tipo, String autor, String descricao) {
        return new CardAlteracao(null, cardId, tipo, autor, descricao, LocalDateTime.now());
    }

    public Long getId() { return id; }
    public Long getCardId() { return cardId; }
    public TipoEvento getTipoEvento() { return tipoEvento; }
    public String getAutor() { return autor; }
    public String getDescricao() { return descricao; }
    public LocalDateTime getDataHora() { return dataHora; }
}
