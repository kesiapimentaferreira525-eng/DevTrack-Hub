package com.devtrack.adapters.in.web.exception;

import com.devtrack.adapters.in.web.dto.ErrorResponse;
import com.devtrack.domain.exception.CardJaHomologadoException;
import com.devtrack.domain.exception.CardNaoEncontradoException;
import com.devtrack.domain.exception.CodigoCardDuplicadoException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CodigoCardDuplicadoException.class)
    public ResponseEntity<ErrorResponse> duplicado(CodigoCardDuplicadoException e) {
        return build(HttpStatus.CONFLICT, e.getMessage(), List.of());
    }

    @ExceptionHandler(CardNaoEncontradoException.class)
    public ResponseEntity<ErrorResponse> naoEncontrado(CardNaoEncontradoException e) {
        return build(HttpStatus.NOT_FOUND, e.getMessage(), List.of());
    }

    @ExceptionHandler(CardJaHomologadoException.class)
    public ResponseEntity<ErrorResponse> homologado(CardJaHomologadoException e) {
        return build(HttpStatus.UNPROCESSABLE_ENTITY, e.getMessage(), List.of());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> validacao(MethodArgumentNotValidException e) {
        List<String> detalhes = e.getBindingResult().getFieldErrors().stream()
                .map(f -> f.getField() + ": " + f.getDefaultMessage()).toList();
        return build(HttpStatus.BAD_REQUEST, "Requisição inválida", detalhes);
    }

    @ExceptionHandler({HttpMessageNotReadableException.class, MethodArgumentTypeMismatchException.class,
            IllegalArgumentException.class})
    public ResponseEntity<ErrorResponse> badRequest(Exception e) {
        String msg = e instanceof IllegalArgumentException ? e.getMessage() : "Corpo ou parâmetro da requisição inválido";
        return build(HttpStatus.BAD_REQUEST, msg, List.of());
    }

    private ResponseEntity<ErrorResponse> build(HttpStatus s, String msg, List<String> detalhes) {
        return ResponseEntity.status(s)
                .body(new ErrorResponse(s.value(), s.getReasonPhrase(), msg, detalhes, LocalDateTime.now()));
    }
}
