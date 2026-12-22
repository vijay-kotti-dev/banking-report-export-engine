package com.vijay.reporting.controller;

import com.vijay.reporting.dto.ReportRecord;
import com.vijay.reporting.service.ReportExportService;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/reports")
public class ReportController {

    private final ReportExportService service;

    public ReportController(ReportExportService service) {
        this.service = service;
    }

    @PostMapping(value = "/export/csv", produces = "text/csv")
    public ResponseEntity<String> exportCsv(@Valid @RequestBody List<ReportRecord> records) {
        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=operations-report.csv")
            .body(service.toSafeCsv(records));
    }

    @PostMapping(value = "/summary/html", produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<String> summaryHtml(@Valid @RequestBody List<ReportRecord> records) {
        return ResponseEntity.ok(service.toHtmlSummary(records));
    }
}
