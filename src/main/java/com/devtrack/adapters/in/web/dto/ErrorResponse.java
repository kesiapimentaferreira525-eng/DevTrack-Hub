package com.devtrack.adapters.in.web.dto;

import java.time.LocalDateTime;
import java.util.List;

public record ErrorResponse(int status, String erro, String mensagem, List<String> detalhes, LocalDateTime timestamp) {}
