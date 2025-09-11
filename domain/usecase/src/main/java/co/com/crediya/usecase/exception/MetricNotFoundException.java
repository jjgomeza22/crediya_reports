package co.com.crediya.usecase.exception;

public class MetricNotFoundException extends RuntimeException {
    public static final String MESSAGE = "Metric ['%s'] not found";
    public MetricNotFoundException(String metric) {
        super(MESSAGE.formatted(metric));
    }
}
