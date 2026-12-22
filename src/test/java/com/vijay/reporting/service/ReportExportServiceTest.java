package com.vijay.reporting.service;

import com.vijay.reporting.dto.ReportRecord;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ReportExportServiceTest {

    private final ReportExportService service = new ReportExportService();

    @Test
    void neutralizesCsvFormulaInjectionAndAggregatesTotals() {
        List<ReportRecord> records = List.of(
            new ReportRecord("REF-1", "=HYPERLINK(bad)", "SETTLED", "EUR", new BigDecimal("125.50"), LocalDate.of(2026, 12, 20)),
            new ReportRecord("REF-2", "Treasury", "SETTLED", "EUR", new BigDecimal("74.50"), LocalDate.of(2026, 12, 21))
        );

        String csv = service.toSafeCsv(records);
        assertThat(csv).contains("'=HYPERLINK(bad)");
        assertThat(service.totalsByCurrency(records).get("EUR")).isEqualByComparingTo("200.00");
        assertThat(service.toHtmlSummary(records)).contains("200.00");
    }
}
