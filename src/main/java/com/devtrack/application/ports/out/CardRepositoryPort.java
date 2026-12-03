package com.devtrack.application.ports.out;

import com.devtrack.domain.enums.Ambiente;
import com.devtrack.domain.model.Card;

import java.util.List;
import java.util.Optional;

public interface CardRepositoryPort {
    Card salvar(Card card);
    Optional<Card> buscarPorId(Long id);
    void excluirPorId(Long id);
    boolean existePorCodigo(String codigoCard);
    List<Card> listarAtivos(String responsavel, Ambiente ambiente, String termo);
}
