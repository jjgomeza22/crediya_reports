package co.com.crediya.usecase.getreportapplicationsapproved;

import co.com.crediya.model.approvedreport.ApprovedReport;
import co.com.crediya.model.approvedreport.gateways.ApprovedReportRepository;
import co.com.crediya.usecase.constants.Metrics;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class GetReportApplicationsApprovedUseCase {
    private final ApprovedReportRepository approvedReportRepository;

    public Mono<ApprovedReport> execute() {
        return approvedReportRepository.findByMetric(Metrics.APPROVED_METRIC);
    }
}
