package com.devtrack.domain.exception;

public class CodigoCardDuplicadoException extends RuntimeException {
    public CodigoCardDuplicadoException(Object ref) {
        super(String.format("Já existe um card cadastrado com o código %s.", ref));
    }
}
