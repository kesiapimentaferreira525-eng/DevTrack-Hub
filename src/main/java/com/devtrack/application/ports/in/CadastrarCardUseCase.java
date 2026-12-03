package com.devtrack.application.ports.in;

import com.devtrack.domain.model.Card;

public interface CadastrarCardUseCase {
    Card cadastrar(String codigoCard, String titulo, String responsavel);
}
