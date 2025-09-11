package co.com.crediya.model.report.gateways;

import co.com.crediya.model.report.Report;
import reactor.core.publisher.Mono;

public interface ReportRepository {
    Mono<Report> findByMetric(String metric);
    Mono<Report> updateMetric(Report report);
}

