package com.devtrack.adapters.in.web.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CardCreateRequest(
        @Schema(example = "CARD-1234") @NotBlank @Size(max = 50) String codigoCard,
        @Schema(example = "Ajustar cálculo de frete") @NotBlank @Size(max = 255) String titulo,
        @Schema(example = "Maria Silva") @NotBlank @Size(max = 120) String responsavel) {}
