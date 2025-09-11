package co.com.crediya.usecase.getreportapplicationsapproved;

import co.com.crediya.model.approvedreport.ApprovedReport;
import co.com.crediya.model.approvedreport.gateways.ApprovedReportRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class GetReportApplicationsApprovedUseCase {
    private final ApprovedReportRepository approvedReportRepository;

    public Mono<ApprovedReport> execute(String metric) {
        return approvedReportRepository.findByMetric(metric);
    }
}
