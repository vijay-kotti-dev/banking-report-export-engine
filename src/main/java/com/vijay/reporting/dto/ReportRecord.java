package com.vijay.reporting.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

public record ReportRecord(
    @NotBlank String referenceId,
    @NotBlank String businessUnit,
    @NotBlank String status,
    @NotBlank String currency,
    @NotNull BigDecimal amount,
    @NotNull LocalDate valueDate
) {}
