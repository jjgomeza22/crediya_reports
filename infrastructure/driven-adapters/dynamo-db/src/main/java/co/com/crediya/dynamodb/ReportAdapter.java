package co.com.crediya.dynamodb;

import co.com.crediya.dynamodb.entity.ReportEntity;
import co.com.crediya.dynamodb.helper.TemplateAdapterOperations;
import co.com.crediya.log.Log;
import co.com.crediya.log.Status;
import co.com.crediya.log.constants.Method;
import co.com.crediya.model.report.Report;
import co.com.crediya.model.report.gateways.ReportRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedAsyncClient;

@Repository
public class ReportAdapter extends TemplateAdapterOperations<
        Report,
        String,
        ReportEntity
        > implements ReportRepository {

    private static final String TABLE_NAME = "reporte_aprobados";

    public ReportAdapter(DynamoDbEnhancedAsyncClient connectionFactory, ObjectMapper mapper) {
        super(connectionFactory, mapper, d -> mapper.map(d, Report.class), TABLE_NAME);
    }

    @Override
    public Mono<Report> findByMetric(String metric) {
        Log.logInfo(Method.FIND_BY_METRIC, this.getClass().getCanonicalName(), metric, Status.EXECUTED.name());
        return super.getById(metric)
                .doOnNext(res -> Log.logInfo(Method.FIND_BY_METRIC, this.getClass().getCanonicalName(), res.toString(), Status.FINALIZED.name()))
                .doOnError(err -> Log.logError(Method.FIND_BY_METRIC, this.getClass().getCanonicalName(), Status.ERROR.name(), "", new Exception(err)));
    }

    @Override
    public Mono<Report> updateMetric(Report report) {
        Log.logInfo(Method.UPDATE_METRIC, this.getClass().getCanonicalName(), report.toString(), Status.EXECUTED.name());
        return super.save(report)
                .doOnNext(res -> Log.logInfo(Method.UPDATE_METRIC, this.getClass().getCanonicalName(), res.toString(), Status.FINALIZED.name()))
                .doOnError(err -> Log.logError(Method.UPDATE_METRIC, this.getClass().getCanonicalName(), Status.ERROR.name(), "", new Exception(err)));
    }
}
