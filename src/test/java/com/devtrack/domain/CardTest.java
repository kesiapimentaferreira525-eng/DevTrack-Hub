package com.devtrack.domain;

import com.devtrack.domain.enums.Ambiente;
import com.devtrack.domain.enums.StatusCard;
import com.devtrack.domain.enums.TipoEvento;
import com.devtrack.domain.exception.CardJaHomologadoException;
import com.devtrack.domain.model.Card;
import com.devtrack.domain.model.CardAlteracao;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CardTest {

    @Test
    void novoCardIniciaEmDesenvolvimentoELocal() {
        Card c = Card.novo("CARD-1", "Título", "Maria");
        assertEquals(StatusCard.EM_DESENVOLVIMENTO, c.getStatus());
        assertEquals(Ambiente.LOCAL, c.getAmbienteAtual());
    }

    @Test
    void diffClassificaEventosPorCampo() {
        Card c = Card.novo("CARD-1", "Título", "Maria");
        List<CardAlteracao> ev = c.atualizar("https://pr/1", "1.0-SNAPSHOT", Ambiente.DEV, null, null, "João");
        assertEquals(List.of(TipoEvento.NOVO_PR, TipoEvento.NOVO_SNAPSHOT, TipoEvento.DEPLOY_REALIZADO),
                ev.stream().map(CardAlteracao::getTipoEvento).toList());
    }

    @Test
    void semMudancaNaoGeraEventos() {
        Card c = Card.novo("CARD-1", "Título", "Maria");
        assertTrue(c.atualizar(null, null, Ambiente.LOCAL, StatusCard.EM_DESENVOLVIMENTO, " ", "João").isEmpty());
    }

    @Test
    void cardHomologadoNaoPodeSerEditado() {
        Card c = Card.novo("CARD-1", "Título", "Maria");
        c.homologar("Maria");
        assertEquals(StatusCard.PRONTO_HOMOLOG, c.getStatus());
        assertThrows(CardJaHomologadoException.class,
                () -> c.atualizar("x", null, null, null, null, "João"));
    }
}
