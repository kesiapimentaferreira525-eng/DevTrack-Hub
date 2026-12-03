package com.devtrack.adapters.in.web.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public record HomologarRequest(@Schema(example = "Maria Silva") @NotBlank String autor) {}
