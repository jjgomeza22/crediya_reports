package co.com.crediya.usecase.updatetotalapprovedreport;

import co.com.crediya.model.gateway.LogGateWay;
import co.com.crediya.model.report.Report;
import co.com.crediya.model.report.gateways.ReportRepository;
import co.com.crediya.model.reportmessage.ReportMessage;
import co.com.crediya.usecase.constants.Metrics;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;

@ExtendWith(MockitoExtension.class)
class UpdateTotalApprovedReportUseCaseTest {
    @InjectMocks
    UpdateTotalApprovedReportUseCase useCase;

    @Mock
    ReportRepository reportRepository;
    @Mock
    LogGateWay logger;

    @BeforeEach
    void setUp() {
        useCase = new UpdateTotalApprovedReportUseCase(
                reportRepository,
                logger
        );
    }

    @Test
    void shouldUpdateAReport() {
        var reportMessage = ReportMessage.builder()
                .state("APPROVED")
                .loanId(2)
                .amount(new BigDecimal(8500000))
                .build();

        var metric = Metrics.APPROVED_METRIC;
        var report = Report.builder()
                .metric(metric)
                .value(BigDecimal.TEN)
                .build();

        var saveReport = report.toBuilder()
                .value(BigDecimal.TEN.add(BigDecimal.ONE))
                .build();

        Mockito.when(reportRepository.findByMetric(Mockito.anyString())).thenReturn(Mono.just(report));
        Mockito.when(reportRepository.updateMetric(Mockito.any(Report.class))).thenReturn(Mono.just(saveReport));

        useCase.execute(reportMessage)
                .as(StepVerifier::create)
                .expectNextMatches(rp -> rp.equals("OK"))
                .verifyComplete();
    }

}