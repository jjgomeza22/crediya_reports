package co.com.crediya.sqs.listener;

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
        return Mono.fromCallable(() -> objectMapper.readValue(body, ApprovedMessageDto.class))
                .flatMap(m -> updateTotalApprovedReportUseCase.execute())
                .onErrorResume(e -> {
                    //log.error("Error al parsear el JSON del mensaje: {}", messageBody, e);
                    return Mono.empty();
                })
                .then();
    }
}
