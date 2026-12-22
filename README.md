# banking-report-export-engine

Clean **Java 21 + Spring Boot 3** reporting and export service for financial/operations records: filters transactions, computes aggregated totals, exports RFC-4180 CSV safely, and generates HTML email summary templates.

## Key Features
- **Filtering & Aggregation:** Filter records by currency/status and compute totals and counts cleanly.
- **CSV Injection-Safe Export:** Properly escapes fields and neutralizes leading formula characters (`=`, `+`, `-`, `@`).
- **HTML Summary Generator:** Produces clean, table-based HTML email snippets ready for notification pipelines.
- **Unit-tested** with JUnit 5.

## Quick Start
```bash
mvn test
mvn spring-boot:run
```

## Example Endpoint
- `POST /api/v1/reports/export/csv` — Accepts JSON transaction items and returns a downloadable CSV file.
- `POST /api/v1/reports/summary/html` — Returns aggregated metrics and an HTML summary block.
