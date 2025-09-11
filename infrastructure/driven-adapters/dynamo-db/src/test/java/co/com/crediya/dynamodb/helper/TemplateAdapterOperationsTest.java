package co.com.crediya.dynamodb.helper;

import co.com.crediya.dynamodb.ReportAdapter;
import co.com.crediya.dynamodb.entity.ReportEntity;
import co.com.crediya.model.report.Report;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.reactivecommons.utils.ObjectMapper;
import reactor.test.StepVerifier;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbAsyncTable;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedAsyncClient;
import software.amazon.awssdk.enhanced.dynamodb.Key;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.services.dynamodb.model.AttributeValue;

import java.math.BigDecimal;
import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

class TemplateAdapterOperationsTest {

    @Mock
    private DynamoDbEnhancedAsyncClient dynamoDbEnhancedAsyncClient;

    @Mock
    private ObjectMapper mapper;

    @Mock
    private DynamoDbAsyncTable<ReportEntity> customerTable;

    private ReportEntity modelEntity;

    private Report model;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        when(dynamoDbEnhancedAsyncClient.table("table_name", TableSchema.fromBean(ReportEntity.class)))
                .thenReturn(customerTable);

        modelEntity = new ReportEntity();
        modelEntity.setMetric("id");
        modelEntity.setValue(BigDecimal.ONE);

        model = new Report();
        model.setMetric("id");
        model.setValue(BigDecimal.ONE);
    }

    @Test
    void modelEntityPropertiesMustNotBeNull() {
        ReportEntity modelEntityUnderTest = new ReportEntity("id", BigDecimal.ONE);

        assertNotNull(modelEntityUnderTest.getMetric());
        assertNotNull(modelEntityUnderTest.getValue());
    }

    @Test
    void testSave() {
        when(customerTable.putItem(modelEntity)).thenReturn(CompletableFuture.runAsync(() -> {
        }));
        when(mapper.map(modelEntity, ReportEntity.class)).thenReturn(modelEntity);

        ReportAdapter reportAdapter =
                new ReportAdapter(dynamoDbEnhancedAsyncClient, mapper);

        StepVerifier.create(reportAdapter.save(model))
                .expectNextCount(1)
                .verifyComplete();
    }

    @Test
    void testGetById() {
        String id = "id";

        when(customerTable.getItem(
                Key.builder().partitionValue(AttributeValue.builder().s(id).build()).build()))
                .thenReturn(CompletableFuture.completedFuture(modelEntity));
        when(mapper.map(modelEntity, Object.class)).thenReturn("value");

        ReportAdapter reportAdapter =
                new ReportAdapter(dynamoDbEnhancedAsyncClient, mapper);

        StepVerifier.create(reportAdapter.getById("id"))
                .expectNext()
                .verifyComplete();
    }

    @Test
    void testDelete() {
        when(mapper.map(modelEntity, ReportEntity.class)).thenReturn(modelEntity);
        when(mapper.map(modelEntity, Object.class)).thenReturn("value");

        when(customerTable.deleteItem(modelEntity))
                .thenReturn(CompletableFuture.completedFuture(modelEntity));

        ReportAdapter reportAdapter =
                new ReportAdapter(dynamoDbEnhancedAsyncClient, mapper);

        StepVerifier.create(reportAdapter.delete(model))
                .expectNext()
                .verifyComplete();
    }
}