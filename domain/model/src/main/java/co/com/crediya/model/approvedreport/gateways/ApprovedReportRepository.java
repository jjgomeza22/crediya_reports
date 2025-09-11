package co.com.crediya.model.approvedreport.gateways;

import co.com.crediya.model.approvedreport.ApprovedReport;
import reactor.core.publisher.Mono;

public interface ApprovedReportRepository {
    Mono<ApprovedReport> findByMetric(String metric);
    Mono<ApprovedReport> updateMetric(ApprovedReport report);
}

