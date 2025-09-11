package co.com.crediya.usecase.updatetotalapprovedreport;

import co.com.crediya.model.approvedreport.ApprovedReport;
import co.com.crediya.model.approvedreport.gateways.ApprovedReportRepository;
import co.com.crediya.usecase.constants.Metrics;
import co.com.crediya.usecase.exception.HandlerExceptions;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class UpdateTotalApprovedReportUseCase {
    private final ApprovedReportRepository approvedReportRepository;

    public Mono<ApprovedReport> execute() {
        return approvedReportRepository.findByMetric(Metrics.APPROVED_METRIC)
                .switchIfEmpty(HandlerExceptions.metricNotFound(Metrics.APPROVED_METRIC))
                .flatMap(report -> {
                    var newValue = report.getValue() + 1;
                    report.setValue(newValue);
                    return approvedReportRepository.updateMetric(report);
                });
                //TODO: ADD LOGS
    }
}
