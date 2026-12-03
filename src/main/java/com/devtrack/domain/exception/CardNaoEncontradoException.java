package com.devtrack.domain.exception;

public class CardNaoEncontradoException extends RuntimeException {
    public CardNaoEncontradoException(Object ref) {
        super(String.format("Card %s não encontrado.", ref));
    }
}
