package co.com.crediya.usecase.getreportapplicationsapproved;

import co.com.crediya.model.approvedreport.ApprovedReport;
import co.com.crediya.model.approvedreport.gateways.ApprovedReportRepository;
import co.com.crediya.usecase.constants.Event;
import co.com.crediya.usecase.constants.Metrics;
import co.com.crediya.model.gateway.LogGateWay;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class GetReportApplicationsApprovedUseCase {
    private final ApprovedReportRepository approvedReportRepository;
    private final LogGateWay logger;

    public Mono<ApprovedReport> execute() {
        var useCase = Event.GET_REPORT_APPLICATIONS_APPROVED.getMethod();
        logger.logInfoExec(useCase, this.getClass().getCanonicalName(), "");
        return approvedReportRepository.findByMetric(Metrics.APPROVED_METRIC)
                .doOnNext(res -> logger.logInfoFin(useCase, this.getClass().getCanonicalName(), res.toString()))
                .doOnError(err -> logger.logError(useCase, this.getClass().getCanonicalName(), "", new Exception(err)));
    }
}
