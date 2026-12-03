package com.devtrack.adapters.out.persistence.entity;

import com.devtrack.domain.enums.Ambiente;
import com.devtrack.domain.enums.StatusCard;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;

@Entity
@Table(name = "cards")
public class CardJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "codigo_card", nullable = false, unique = true, length = 50)
    private String codigoCard;
    @Column(nullable = false)
    private String titulo;
    @Column(nullable = false, length = 120)
    private String responsavel;
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = false, length = 30)
    private StatusCard status;
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "ambiente_atual", nullable = false, length = 10)
    private Ambiente ambienteAtual;
    @Column(name = "link_pr", length = 500)
    private String linkPr;
    @Column(name = "versao_snapshot", length = 100)
    private String versaoSnapshot;
    @Column(name = "data_criacao", nullable = false)
    private LocalDateTime dataCriacao;
    @Column(name = "ultima_atualizacao", nullable = false)
    private LocalDateTime ultimaAtualizacao;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCodigoCard() { return codigoCard; }
    public void setCodigoCard(String v) { this.codigoCard = v; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String v) { this.titulo = v; }
    public String getResponsavel() { return responsavel; }
    public void setResponsavel(String v) { this.responsavel = v; }
    public StatusCard getStatus() { return status; }
    public void setStatus(StatusCard v) { this.status = v; }
    public Ambiente getAmbienteAtual() { return ambienteAtual; }
    public void setAmbienteAtual(Ambiente v) { this.ambienteAtual = v; }
    public String getLinkPr() { return linkPr; }
    public void setLinkPr(String v) { this.linkPr = v; }
    public String getVersaoSnapshot() { return versaoSnapshot; }
    public void setVersaoSnapshot(String v) { this.versaoSnapshot = v; }
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime v) { this.dataCriacao = v; }
    public LocalDateTime getUltimaAtualizacao() { return ultimaAtualizacao; }
    public void setUltimaAtualizacao(LocalDateTime v) { this.ultimaAtualizacao = v; }
}
