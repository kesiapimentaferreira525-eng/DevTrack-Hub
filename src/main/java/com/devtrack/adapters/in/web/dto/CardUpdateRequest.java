package com.devtrack.adapters.in.web.dto;

import com.devtrack.domain.enums.Ambiente;
import com.devtrack.domain.enums.StatusCard;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CardUpdateRequest(
        @Schema(example = "https://github.com/org/repo/pull/42") @Size(max = 500) String linkPr,
        @Schema(example = "1.4.0-SNAPSHOT") @Size(max = 100) String versaoSnapshot,
        @Schema(example = "DEV") Ambiente ambienteAtual,
        @Schema(example = "PR_ABERTO") StatusCard status,
        @Schema(example = "Deploy para validação do QA") @Size(max = 800) String observacao,
        @Schema(example = "João Souza") @NotBlank @Size(max = 120) String autor) {}
