package co.com.crediya.dynamodb;

import co.com.crediya.dynamodb.entity.ReportEntity;
import co.com.crediya.model.report.Report;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.reactivecommons.utils.ObjectMapper;
import reactor.test.StepVerifier;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbAsyncTable;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedAsyncClient;
import software.amazon.awssdk.enhanced.dynamodb.Key;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;

import java.math.BigDecimal;
import java.util.concurrent.CompletableFuture;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;

@ExtendWith(MockitoExtension.class)
class ReportAdapterTest {
    private ReportAdapter reportAdapter;

    @Mock
    ObjectMapper mapper;

    @Mock
    DynamoDbAsyncTable<ReportEntity> customerTable;

    @Mock
    DynamoDbEnhancedAsyncClient connectionFactory;

    private final Report report = Report.builder()
            .metric("total_aprobados")
            .value(BigDecimal.ONE)
            .build();

    private final ReportEntity reportEntity = new ReportEntity(
            "total_aprobados",
            BigDecimal.ONE
    );

    @BeforeEach
    void setUp() {
        Mockito.when(connectionFactory.table(eq("reporte_aprobados"), any(TableSchema.class)))
                .thenReturn(customerTable);

        reportAdapter = new ReportAdapter(connectionFactory, mapper);
    }

    @Test
    void findByMetric() {
        Mockito.when(customerTable.getItem(any(Key.class)))
                .thenReturn(CompletableFuture.completedFuture(reportEntity));

        Mockito.when(mapper.map(reportEntity, Report.class)).thenReturn(report);

        StepVerifier.create(reportAdapter.findByMetric("total_aprobados"))
                .expectNextMatches(rp -> "total_aprobados".equals(rp.getMetric()) && rp.getValue().compareTo(BigDecimal.ONE) == 0)
                .verifyComplete();
    }

    @Test
    void updateMetric() {
        Mockito.when(customerTable.putItem(any(ReportEntity.class)))
                .thenReturn(CompletableFuture.completedFuture(null));

        Mockito.when(mapper.map(any(Report.class), eq(ReportEntity.class)))
                .thenReturn(reportEntity);

        StepVerifier.create(reportAdapter.updateMetric(report))
                .expectNextMatches(rp -> "total_aprobados".equals(rp.getMetric()) && rp.getValue().compareTo(BigDecimal.ONE) == 0)
                .verifyComplete();
    }
}