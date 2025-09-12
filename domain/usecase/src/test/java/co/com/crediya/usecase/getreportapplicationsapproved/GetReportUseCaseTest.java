package co.com.crediya.usecase.getreportapplicationsapproved;

import co.com.crediya.model.gateway.LogGateWay;
import co.com.crediya.model.report.Report;
import co.com.crediya.model.report.gateways.ReportRepository;
import co.com.crediya.usecase.constants.Metrics;
import co.com.crediya.usecase.exception.MetricNotFoundException;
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
class GetReportUseCaseTest {
    @InjectMocks
    GetReportUseCase getReportUseCase;

    @Mock
    ReportRepository reportRepository;
    @Mock
    LogGateWay logger;

    @BeforeEach
    void setUp() {
        getReportUseCase = new GetReportUseCase(
          reportRepository,
          logger
        );
    }

    @Test
    void shouldReturnMetric() {
        var reportName = Metrics.TOTAL_AMOUNT;
        var rp = Report.builder()
                .metric(reportName)
                .value(BigDecimal.ONE)
                .build();

        Mockito.when(reportRepository.findByMetric(Mockito.anyString())).thenReturn(Mono.just(rp));

        getReportUseCase.execute(reportName)
                .as(StepVerifier::create)
                .expectNextMatches(report -> report.getMetric().equals(reportName))
                .verifyComplete();

    }

    @Test
    void shouldReturnMetricNotFoundException() {
        Mockito.when(reportRepository.findByMetric(Mockito.anyString())).thenReturn(Mono.empty());

        getReportUseCase.execute(Metrics.TOTAL_AMOUNT)
                .as(StepVerifier::create)
                .expectError(MetricNotFoundException.class)
                .verify();

    }

}