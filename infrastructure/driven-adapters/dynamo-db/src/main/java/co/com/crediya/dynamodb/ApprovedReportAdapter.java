package co.com.crediya.dynamodb;

import co.com.crediya.dynamodb.entity.ApprovedReportEntity;
import co.com.crediya.dynamodb.helper.TemplateAdapterOperations;
import co.com.crediya.log.Log;
import co.com.crediya.log.Status;
import co.com.crediya.log.constants.Method;
import co.com.crediya.model.approvedreport.ApprovedReport;
import co.com.crediya.model.approvedreport.gateways.ApprovedReportRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedAsyncClient;

@Repository
public class ApprovedReportAdapter extends TemplateAdapterOperations<
        ApprovedReport,
        String,
        ApprovedReportEntity
        > implements ApprovedReportRepository {

    private static final String TABLE_NAME = "reporte_aprobados";

    public ApprovedReportAdapter(DynamoDbEnhancedAsyncClient connectionFactory, ObjectMapper mapper) {
        super(connectionFactory, mapper, d -> mapper.map(d, ApprovedReport.class), TABLE_NAME);
    }

    @Override
    public Mono<ApprovedReport> findByMetric(String metric) {
        Log.logInfo(Method.FIND_BY_METRIC, this.getClass().getCanonicalName(), metric, Status.EXECUTED.name());
        return super.getById(metric)
                .doOnNext(res -> Log.logInfo(Method.FIND_BY_METRIC, this.getClass().getCanonicalName(), res.toString(), Status.FINALIZED.name()))
                .doOnError(err -> Log.logError(Method.FIND_BY_METRIC, this.getClass().getCanonicalName(), Status.ERROR.name(), "", new Exception(err)));
    }

    @Override
    public Mono<ApprovedReport> updateMetric(ApprovedReport report) {
        Log.logInfo(Method.UPDATE_METRIC, this.getClass().getCanonicalName(), report.toString(), Status.EXECUTED.name());
        return super.save(report)
                .doOnNext(res -> Log.logInfo(Method.UPDATE_METRIC, this.getClass().getCanonicalName(), res.toString(), Status.FINALIZED.name()))
                .doOnError(err -> Log.logError(Method.UPDATE_METRIC, this.getClass().getCanonicalName(), Status.ERROR.name(), "", new Exception(err)));
    }
}
