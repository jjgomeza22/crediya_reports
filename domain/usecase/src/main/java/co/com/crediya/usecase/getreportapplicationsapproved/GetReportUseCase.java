package co.com.crediya.usecase.getreportapplicationsapproved;

import co.com.crediya.model.gateway.LogGateWay;
import co.com.crediya.model.report.Report;
import co.com.crediya.model.report.gateways.ReportRepository;
import co.com.crediya.usecase.constants.Event;
import co.com.crediya.usecase.exception.HandlerExceptions;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class GetReportUseCase {
    private final ReportRepository reportRepository;
    private final LogGateWay logger;

    public Mono<Report> execute(String metric) {
        var useCase = Event.GET_REPORT.getMethod();
        logger.logInfoExec(useCase, this.getClass().getCanonicalName(), "");
        return reportRepository.findByMetric(metric)
                .switchIfEmpty(HandlerExceptions.metricNotFound(metric))
                .doOnNext(res -> logger.logInfoFin(useCase, this.getClass().getCanonicalName(), res.toString()))
                .doOnError(err -> logger.logError(useCase, this.getClass().getCanonicalName(), "", new Exception(err)));
    }
}
