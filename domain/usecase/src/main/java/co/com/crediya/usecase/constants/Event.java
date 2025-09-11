package co.com.crediya.usecase.constants;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum Event {
    GET_REPORT("GetReportUseCase"),
    UPDATE_TOTAL_APPROVED_REPORT("UpdateTotalApprovedReportUseCase"),
    UPDATE_TOTAL_AMOUNT_REPORT("updateTotalAmountMetric");

    public final String method;
}
