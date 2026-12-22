package com.vijay.reporting.service;

import com.vijay.reporting.dto.ReportRecord;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ReportExportService {

    public String toSafeCsv(List<ReportRecord> records) {
        StringBuilder sb = new StringBuilder();
        sb.append("referenceId,businessUnit,status,currency,amount,valueDate\n");
        for (ReportRecord r : records) {
            sb.append(escapeCsv(r.referenceId())).append(',')
              .append(escapeCsv(r.businessUnit())).append(',')
              .append(escapeCsv(r.status())).append(',')
              .append(escapeCsv(r.currency())).append(',')
              .append(r.amount().toPlainString()).append(',')
              .append(r.valueDate())
              .append('\n');
        }
        return sb.toString();
    }

    public Map<String, BigDecimal> totalsByCurrency(List<ReportRecord> records) {
        return records.stream().collect(Collectors.groupingBy(
            ReportRecord::currency,
            Collectors.reducing(BigDecimal.ZERO, ReportRecord::amount, BigDecimal::add)
        ));
    }

    public String toHtmlSummary(List<ReportRecord> records) {
        Map<String, BigDecimal> totals = totalsByCurrency(records);
        StringBuilder rows = new StringBuilder();
        totals.forEach((ccy, sum) ->
            rows.append("<tr><td style='padding:6px;border:1px solid #ddd;'>")
                .append(escapeHtml(ccy))
                .append("</td><td style='padding:6px;border:1px solid #ddd;text-align:right;'>")
                .append(sum.toPlainString())
                .append("</td></tr>")
        );
        return "<div style='font-family:Arial,sans-serif;'>"
            + "<h3>Operations Report Summary</h3>"
            + "<p>Total records processed: <strong>" + records.size() + "</strong></p>"
            + "<table style='border-collapse:collapse;'>"
            + "<thead><tr><th style='padding:6px;border:1px solid #ddd;'>Currency</th>"
            + "<th style='padding:6px;border:1px solid #ddd;'>Total Amount</th></tr></thead>"
            + "<tbody>" + rows + "</tbody></table></div>";
    }

    static String escapeCsv(String value) {
        if (value == null) return "";
        String sanitized = value;
        if (!sanitized.isEmpty() && "=+-@".indexOf(sanitized.charAt(0)) >= 0) {
            sanitized = "'" + sanitized;
        }
        boolean needsQuotes = sanitized.contains(",") || sanitized.contains("\"") || sanitized.contains("\n");
        sanitized = sanitized.replace("\"", "\"\"");
        return needsQuotes ? "\"" + sanitized + "\"" : sanitized;
    }

    static String escapeHtml(String value) {
        if (value == null) return "";
        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;");
    }
}
