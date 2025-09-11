package co.com.crediya.sqs.listener;

import co.com.crediya.log.Log;
import co.com.crediya.log.Status;
import co.com.crediya.log.constants.Event;
import co.com.crediya.sqs.listener.dto.ApprovedMessageDto;
import co.com.crediya.usecase.updatetotalapprovedreport.UpdateTotalApprovedReportUseCase;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.services.sqs.model.Message;

import java.util.function.Function;

@Service
@RequiredArgsConstructor
public class SQSProcessor implements Function<Message, Mono<Void>> {
    private final UpdateTotalApprovedReportUseCase updateTotalApprovedReportUseCase;
    private final ObjectMapper objectMapper;

    @Override
    public Mono<Void> apply(Message message) {
        String body = message.body();
        Log.logInfo(Event.SQS_APPLY_LISTENER, this.getClass().getCanonicalName(), body, Status.EXECUTED.name());
        return Mono.fromCallable(() -> objectMapper.readValue(body, ApprovedMessageDto.class))
                .flatMap(m -> updateTotalApprovedReportUseCase.execute())
                .onErrorResume(e -> {
                    Log.logInfo(Event.SQS_APPLY_LISTENER, this.getClass().getCanonicalName(), e.getMessage(), Status.ERROR.name());
                    return Mono.empty();
                })
                .doOnNext(ms -> Log.logInfo(Event.SQS_APPLY_LISTENER, this.getClass().getCanonicalName(), body, Status.FINALIZED.name()))
                .then();
    }
}
