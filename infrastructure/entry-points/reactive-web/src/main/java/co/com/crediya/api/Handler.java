package co.com.crediya.api;

import co.com.crediya.usecase.getreportapplicationsapproved.GetReportApplicationsApprovedUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class Handler {
    private final GetReportApplicationsApprovedUseCase getReportApplicationsApprovedUseCase;

    public Mono<ServerResponse> healthCheck() {
        return ServerResponse.ok().bodyValue("OK");
    }

    public Mono<ServerResponse> generateReports() {
        return getReportApplicationsApprovedUseCase.execute()
                .flatMap(ServerResponse.ok()::bodyValue);
    }
}
