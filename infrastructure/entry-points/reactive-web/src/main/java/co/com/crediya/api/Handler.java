package co.com.crediya.api;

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

    public Mono<ServerResponse> healthCheck(ServerRequest serverRequest) {
        return ServerResponse.ok().bodyValue("OK");
    }

    public Mono<ServerResponse> generateReports(ServerRequest request) {
        var metric = "total_aprobados";
        return getReportApplicationsApprovedUseCase.execute(metric)
                .flatMap(ServerResponse.ok()::bodyValue);
    }
}
