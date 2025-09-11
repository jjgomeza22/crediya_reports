package co.com.crediya.dynamodb.helper;

import co.com.crediya.dynamodb.ApprovedReportTemplateAdapter;
import co.com.crediya.dynamodb.entity.ApprovedReportEntity;
import co.com.crediya.model.approvedreport.ApprovedReport;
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
import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

class TemplateAdapterOperationsTest {

    @Mock
    private DynamoDbEnhancedAsyncClient dynamoDbEnhancedAsyncClient;

    @Mock
    private ObjectMapper mapper;

    @Mock
    private DynamoDbAsyncTable<ApprovedReportEntity> customerTable;

    private ApprovedReportEntity modelEntity;

    private ApprovedReport model;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        when(dynamoDbEnhancedAsyncClient.table("table_name", TableSchema.fromBean(ApprovedReportEntity.class)))
                .thenReturn(customerTable);

        modelEntity = new ApprovedReportEntity();
        modelEntity.setMetric("id");
        modelEntity.setValue(1);

        model = new ApprovedReport();
        model.setMetric("id");
        model.setValue(1);
    }

    @Test
    void modelEntityPropertiesMustNotBeNull() {
        ApprovedReportEntity modelEntityUnderTest = new ApprovedReportEntity("id", 1);

        assertNotNull(modelEntityUnderTest.getMetric());
        assertNotNull(modelEntityUnderTest.getValue());
    }

    @Test
    void testSave() {
        when(customerTable.putItem(modelEntity)).thenReturn(CompletableFuture.runAsync(()->{}));
        when(mapper.map(modelEntity, ApprovedReportEntity.class)).thenReturn(modelEntity);

        ApprovedReportTemplateAdapter approvedReportTemplateAdapter =
                new ApprovedReportTemplateAdapter(dynamoDbEnhancedAsyncClient, mapper);

        StepVerifier.create(approvedReportTemplateAdapter.save(model))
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

        ApprovedReportTemplateAdapter approvedReportTemplateAdapter =
                new ApprovedReportTemplateAdapter(dynamoDbEnhancedAsyncClient, mapper);

        StepVerifier.create(approvedReportTemplateAdapter.getById("id"))
                .expectNext()
                .verifyComplete();
    }

    @Test
    void testDelete() {
        when(mapper.map(modelEntity, ApprovedReportEntity.class)).thenReturn(modelEntity);
        when(mapper.map(modelEntity, Object.class)).thenReturn("value");

        when(customerTable.deleteItem(modelEntity))
                .thenReturn(CompletableFuture.completedFuture(modelEntity));

        ApprovedReportTemplateAdapter approvedReportTemplateAdapter =
                new ApprovedReportTemplateAdapter(dynamoDbEnhancedAsyncClient, mapper);

        StepVerifier.create(approvedReportTemplateAdapter.delete(model))
                .expectNext()
                .verifyComplete();
    }
}