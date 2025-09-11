package co.com.crediya.dynamodb;

import co.com.crediya.dynamodb.entity.ApprovedReportEntity;
import co.com.crediya.dynamodb.helper.TemplateAdapterOperations;
import co.com.crediya.model.approvedreport.ApprovedReport;
import co.com.crediya.model.approvedreport.gateways.ApprovedReportRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedAsyncClient;

@Repository
public class ApprovedReportTemplateAdapter extends TemplateAdapterOperations<
        ApprovedReport,
        String,
        ApprovedReportEntity
        > implements ApprovedReportRepository {

    private static final String TABLE_NAME = "reporte_aprobados";

    public ApprovedReportTemplateAdapter(DynamoDbEnhancedAsyncClient connectionFactory, ObjectMapper mapper) {
        super(connectionFactory, mapper, d -> mapper.map(d, ApprovedReport.class), TABLE_NAME);
    }

    @Override
    public Mono<ApprovedReport> findByMetric(String metric) {
        return super.getById(metric);
    }

    @Override
    public Mono<ApprovedReport> updateMetric(ApprovedReport report) {
        return super.save(report);
    }
}
