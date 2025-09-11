package co.com.crediya.usecase.constants;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum Event {
    GET_REPORT_APPLICATIONS_APPROVED("GetReportApplicationsApprovedUseCase"),
    UPDATE_TOTAL_APPROVED_REPORT("UpdateTotalApprovedReportUseCase");

    public final String method;
}
