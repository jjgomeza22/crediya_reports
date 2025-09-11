package co.com.crediya.log;

import co.com.crediya.model.gateway.LogGateWay;
import org.springframework.stereotype.Component;

@Component
public class LogCase implements LogGateWay {
    @Override
    public void logInfoExec(String event, String source, String message) {
        Log.logInfo(event, source, message, Status.EXECUTED.name());
    }

    @Override
    public void logInfoFin(String event, String source, String message) {
        Log.logInfo(event, source, message, Status.FINALIZED.name());
    }

    @Override
    public void logError(String event, String source, String message, Exception ex) {
        Log.logError(event, source, message, Status.ERROR.name(), ex);
    }
}
