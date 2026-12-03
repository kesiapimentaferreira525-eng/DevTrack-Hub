package com.devtrack.domain.model;

import com.devtrack.domain.enums.Ambiente;
import com.devtrack.domain.enums.StatusCard;
import com.devtrack.domain.enums.TipoEvento;
import com.devtrack.domain.exception.CardJaHomologadoException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Entidade de domínio rica: sem anotações de framework. */
public class Card {
    private Long id;
    private String codigoCard;
    private String titulo;
    private String responsavel;
    private StatusCard status;
    private Ambiente ambienteAtual;
    private String linkPr;
    private String versaoSnapshot;
    private LocalDateTime dataCriacao;
    private LocalDateTime ultimaAtualizacao;

    public Card(Long id, String codigoCard, String titulo, String responsavel, StatusCard status,
                Ambiente ambienteAtual, String linkPr, String versaoSnapshot,
                LocalDateTime dataCriacao, LocalDateTime ultimaAtualizacao) {
        this.id = id;
        this.codigoCard = codigoCard;
        this.titulo = titulo;
        this.responsavel = responsavel;
        this.status = status;
        this.ambienteAtual = ambienteAtual;
        this.linkPr = linkPr;
        this.versaoSnapshot = versaoSnapshot;
        this.dataCriacao = dataCriacao;
        this.ultimaAtualizacao = ultimaAtualizacao;
    }

    public static Card novo(String codigoCard, String titulo, String responsavel) {
        LocalDateTime agora = LocalDateTime.now();
        return new Card(null, codigoCard.trim(), titulo.trim(), responsavel.trim(),
                StatusCard.EM_DESENVOLVIMENTO, Ambiente.LOCAL, null, null, agora, agora);
    }

    public boolean isHomologado() {
        return status == StatusCard.PRONTO_HOMOLOG;
    }

    public void validarPodeEditar() {
        if (isHomologado()) {
            throw new CardJaHomologadoException(codigoCard);
        }
    }

    /**
     * Aplica a atualização técnica e devolve os eventos de histórico gerados pelo diff
     * entre o estado anterior e o novo.
     */
    public List<CardAlteracao> atualizar(String novoLinkPr, String novaVersaoSnapshot, Ambiente novoAmbiente,
                                         StatusCard novoStatus, String observacao, String autor) {
        validarPodeEditar();
        if (novoStatus == StatusCard.PRONTO_HOMOLOG) {
            throw new IllegalArgumentException("Use o endpoint de homologação para enviar o card para homologação.");
        }
        List<CardAlteracao> eventos = new ArrayList<>();

        if (novoLinkPr != null && !Objects.equals(blankToNull(novoLinkPr), linkPr)) {
            eventos.add(CardAlteracao.novo(id, TipoEvento.NOVO_PR, autor,
                    "Link do PR alterado de '" + nvl(linkPr) + "' para '" + nvl(blankToNull(novoLinkPr)) + "'"));
            linkPr = blankToNull(novoLinkPr);
        }
        if (novaVersaoSnapshot != null && !Objects.equals(blankToNull(novaVersaoSnapshot), versaoSnapshot)) {
            eventos.add(CardAlteracao.novo(id, TipoEvento.NOVO_SNAPSHOT, autor,
                    "Snapshot alterado de '" + nvl(versaoSnapshot) + "' para '" + nvl(blankToNull(novaVersaoSnapshot)) + "'"));
            versaoSnapshot = blankToNull(novaVersaoSnapshot);
        }
        if (novoAmbiente != null && novoAmbiente != ambienteAtual) {
            eventos.add(CardAlteracao.novo(id, TipoEvento.DEPLOY_REALIZADO, autor,
                    "Deploy realizado: " + ambienteAtual + " → " + novoAmbiente));
            ambienteAtual = novoAmbiente;
        }
        if (novoStatus != null && novoStatus != status) {
            eventos.add(CardAlteracao.novo(id, TipoEvento.EDICAO_DADOS, autor,
                    "Status alterado: " + status + " → " + novoStatus));
            status = novoStatus;
        }
        if (observacao != null && !observacao.isBlank()) {
            eventos.add(CardAlteracao.novo(id, TipoEvento.EDICAO_DADOS, autor, "Observação: " + observacao.trim()));
        }
        if (!eventos.isEmpty()) {
            ultimaAtualizacao = LocalDateTime.now();
        }
        return eventos;
    }

    public CardAlteracao homologar(String autor) {
        validarPodeEditar();
        status = StatusCard.PRONTO_HOMOLOG;
        ultimaAtualizacao = LocalDateTime.now();
        return CardAlteracao.novo(id, TipoEvento.ENVIO_HOMOLOGACAO, autor,
                "Card enviado para homologação a partir do ambiente " + ambienteAtual);
    }

    private static String blankToNull(String v) { return v == null || v.isBlank() ? null : v.trim(); }
    private static String nvl(String v) { return v == null ? "-" : v; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCodigoCard() { return codigoCard; }
    public String getTitulo() { return titulo; }
    public String getResponsavel() { return responsavel; }
    public StatusCard getStatus() { return status; }
    public Ambiente getAmbienteAtual() { return ambienteAtual; }
    public String getLinkPr() { return linkPr; }
    public String getVersaoSnapshot() { return versaoSnapshot; }
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public LocalDateTime getUltimaAtualizacao() { return ultimaAtualizacao; }
}
