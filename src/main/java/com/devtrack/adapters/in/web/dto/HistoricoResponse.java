package com.devtrack.adapters.in.web.dto;

import com.devtrack.domain.enums.TipoEvento;

import java.time.LocalDateTime;

public record HistoricoResponse(Long id, TipoEvento tipoEvento, String autor, String descricao, LocalDateTime dataHora) {}
