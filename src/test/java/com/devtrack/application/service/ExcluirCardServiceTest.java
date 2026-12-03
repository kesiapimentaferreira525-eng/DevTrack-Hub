package com.devtrack.application.service;

import com.devtrack.application.ports.out.CardRepositoryPort;
import com.devtrack.domain.exception.CardNaoEncontradoException;
import com.devtrack.domain.model.Card;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExcluirCardServiceTest {
    @Mock
    private CardRepositoryPort cardRepository;

    @InjectMocks
    private ExcluirCardService service;

    @Test
    void excluiCardExistente() {
        when(cardRepository.buscarPorId(7L)).thenReturn(Optional.of(Card.novo("CARD-7", "Teste", "Maria")));

        service.excluir(7L);

        verify(cardRepository).excluirPorId(7L);
    }

    @Test
    void cardInexistenteNaoEExcluido() {
        when(cardRepository.buscarPorId(7L)).thenReturn(Optional.empty());

        assertThrows(CardNaoEncontradoException.class, () -> service.excluir(7L));

        verify(cardRepository, never()).excluirPorId(anyLong());
    }
}
