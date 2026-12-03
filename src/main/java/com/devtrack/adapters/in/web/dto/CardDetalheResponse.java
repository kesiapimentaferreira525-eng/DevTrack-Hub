package com.devtrack.adapters.in.web.dto;

import java.util.List;

public record CardDetalheResponse(CardResponse card, List<HistoricoResponse> historico) {}
