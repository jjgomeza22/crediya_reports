package co.com.crediya.model.gateway;

public interface LogGateWay {
    void logInfoExec(String event, String source, String message);
    void logInfoFin(String event, String source, String message);
    void logError(String event, String source, String message, Exception ex);
}
