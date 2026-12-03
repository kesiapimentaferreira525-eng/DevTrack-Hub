package com.devtrack.adapters.in.web.dto;

import com.devtrack.domain.enums.Ambiente;
import com.devtrack.domain.enums.StatusCard;

import java.time.LocalDateTime;

public record CardResponse(Long id, String codigoCard, String titulo, String responsavel, StatusCard status,
                           Ambiente ambienteAtual, String linkPr, String versaoSnapshot,
                           LocalDateTime dataCriacao, LocalDateTime ultimaAtualizacao) {}
