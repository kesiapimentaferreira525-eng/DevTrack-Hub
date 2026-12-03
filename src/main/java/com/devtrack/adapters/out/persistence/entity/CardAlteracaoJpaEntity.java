package com.devtrack.adapters.out.persistence.entity;

import com.devtrack.domain.enums.TipoEvento;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;

@Entity
@Table(name = "card_alteracoes")
public class CardAlteracaoJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "card_id", nullable = false)
    private Long cardId;
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "tipo_evento", nullable = false, length = 30)
    private TipoEvento tipoEvento;
    @Column(nullable = false, length = 120)
    private String autor;
    @Column(nullable = false, length = 1000)
    private String descricao;
    @Column(name = "data_hora", nullable = false)
    private LocalDateTime dataHora;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getCardId() { return cardId; }
    public void setCardId(Long v) { this.cardId = v; }
    public TipoEvento getTipoEvento() { return tipoEvento; }
    public void setTipoEvento(TipoEvento v) { this.tipoEvento = v; }
    public String getAutor() { return autor; }
    public void setAutor(String v) { this.autor = v; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String v) { this.descricao = v; }
    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime v) { this.dataHora = v; }
}
