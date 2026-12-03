package com.devtrack.application.ports.in;

import com.devtrack.domain.model.Card;

public interface HomologarCardUseCase {
    Card homologar(Long id, String autor);
}
