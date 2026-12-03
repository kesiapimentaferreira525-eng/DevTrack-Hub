package com.devtrack.domain.exception;

public class CardJaHomologadoException extends RuntimeException {
    public CardJaHomologadoException(Object ref) {
        super(String.format("O card %s já foi enviado para homologação e não pode ser editado.", ref));
    }
}
