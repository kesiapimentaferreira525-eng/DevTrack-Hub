package com.devtrack.application.ports.in;

import com.devtrack.domain.enums.Ambiente;
import com.devtrack.domain.enums.StatusCard;
import com.devtrack.domain.model.Card;

public interface AtualizarCardUseCase {
    Card atualizar(Long id, AtualizarCardCommand command);

    record AtualizarCardCommand(String linkPr, String versaoSnapshot, Ambiente ambienteAtual,
                                StatusCard status, String observacao, String autor) {}
}
