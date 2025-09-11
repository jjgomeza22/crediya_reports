package co.com.crediya.usecase.updatetotalapprovedreport;

import co.com.crediya.model.report.Report;
import co.com.crediya.model.report.gateways.ReportRepository;
import co.com.crediya.model.reportmessage.ReportMessage;
import co.com.crediya.usecase.constants.Event;
import co.com.crediya.usecase.constants.Metrics;
import co.com.crediya.usecase.exception.HandlerExceptions;
import co.com.crediya.model.gateway.LogGateWay;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

@RequiredArgsConstructor
public class UpdateTotalApprovedReportUseCase {
    private final ReportRepository reportRepository;
    private final LogGateWay logger;

    public Mono<String> execute(ReportMessage message) {
        return Mono.zip(updateTotalApprovedMetric(), updateTotalAmountMetric(message))
                .thenReturn("OK");
    }

    private Mono<Report> updateTotalApprovedMetric() {
        var useCase = Event.UPDATE_TOTAL_APPROVED_REPORT.getMethod();
        logger.logInfoExec(useCase, this.getClass().getCanonicalName(), "");
        return reportRepository.findByMetric(Metrics.APPROVED_METRIC)
                .switchIfEmpty(HandlerExceptions.metricNotFound(Metrics.APPROVED_METRIC))
                .flatMap(report -> {
                    var newValue = report.getValue().add(BigDecimal.ONE);
                    report.setValue(newValue);
                    return reportRepository.updateMetric(report);
                })
                .doOnNext(res -> logger.logInfoFin(useCase, this.getClass().getCanonicalName(), res.toString()))
                .doOnError(err -> logger.logError(useCase, this.getClass().getCanonicalName(), "", new Exception(err)));
    }

    private Mono<Report> updateTotalAmountMetric(ReportMessage message) {
        var useCase = Event.UPDATE_TOTAL_AMOUNT_REPORT.getMethod();
        logger.logInfoExec(useCase, this.getClass().getCanonicalName(), "");
        return reportRepository.findByMetric(Metrics.TOTAL_AMOUNT)
                .switchIfEmpty(HandlerExceptions.metricNotFound(Metrics.TOTAL_AMOUNT))
                .flatMap(report -> {
                    var newValue = report.getValue().add(message.getAmount()) ;
                    report.setValue(newValue);
                    return reportRepository.updateMetric(report);
                })
                .doOnNext(res -> logger.logInfoFin(useCase, this.getClass().getCanonicalName(), res.toString()))
                .doOnError(err -> logger.logError(useCase, this.getClass().getCanonicalName(), "", new Exception(err)));
    }
}
