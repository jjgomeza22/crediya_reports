package co.com.crediya.usecase.updatetotalapprovedreport;

import co.com.crediya.model.approvedreport.ApprovedReport;
import co.com.crediya.model.approvedreport.gateways.ApprovedReportRepository;
import co.com.crediya.usecase.constants.Event;
import co.com.crediya.usecase.constants.Metrics;
import co.com.crediya.usecase.exception.HandlerExceptions;
import co.com.crediya.model.gateway.LogGateWay;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class UpdateTotalApprovedReportUseCase {
    private final ApprovedReportRepository approvedReportRepository;
    private final LogGateWay logger;

    public Mono<ApprovedReport> execute() {
        var useCase = Event.UPDATE_TOTAL_APPROVED_REPORT.getMethod();
        logger.logInfoExec(useCase, this.getClass().getCanonicalName(), "");
        return approvedReportRepository.findByMetric(Metrics.APPROVED_METRIC)
                .switchIfEmpty(HandlerExceptions.metricNotFound(Metrics.APPROVED_METRIC))
                .flatMap(report -> {
                    var newValue = report.getValue() + 1;
                    report.setValue(newValue);
                    return approvedReportRepository.updateMetric(report);
                })
                .doOnNext(res -> logger.logInfoFin(useCase, this.getClass().getCanonicalName(), res.toString()))
                .doOnError(err -> logger.logError(useCase, this.getClass().getCanonicalName(), "", new Exception(err)));

    }
}
