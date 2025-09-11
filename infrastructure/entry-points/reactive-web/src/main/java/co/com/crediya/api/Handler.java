package co.com.crediya.api;

import co.com.crediya.log.Log;
import co.com.crediya.log.Status;
import co.com.crediya.log.constants.Event;
import co.com.crediya.usecase.getreportapplicationsapproved.GetReportApplicationsApprovedUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class Handler {
    private final GetReportApplicationsApprovedUseCase getReportApplicationsApprovedUseCase;

    public Mono<ServerResponse> healthCheck() {
        return ServerResponse.ok().bodyValue("OK");
    }

    public Mono<ServerResponse> generateReports(ServerRequest request) {
        var endpoint = request.path();
        Log.logInfo(Event.GENERATE_REPORTS, this.getClass().getCanonicalName().concat(endpoint), "", Status.EXECUTED.name());
        return getReportApplicationsApprovedUseCase.execute()
                .doOnNext(res -> Log.logInfo(Event.GENERATE_REPORTS, this.getClass().getCanonicalName().concat(endpoint), "", Status.FINALIZED.name()))
                .flatMap(ServerResponse.ok()::bodyValue)
                .doOnError(err -> Log.logError(Event.GENERATE_REPORTS, this.getClass().getCanonicalName().concat(endpoint), Status.ERROR.name(), "", new Exception(err)));
    }
}
