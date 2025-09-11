package co.com.crediya.usecase.exception;

import reactor.core.publisher.Mono;

public class HandlerExceptions {
    public static <T> Mono<T> metricNotFound(String metric) {
        return Mono.error(new MetricNotFoundException(metric));
    }
}
