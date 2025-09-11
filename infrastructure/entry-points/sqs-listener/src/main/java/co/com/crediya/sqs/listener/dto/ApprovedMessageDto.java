package co.com.crediya.sqs.listener.dto;

public record ApprovedMessageDto(
        String state,
        int loanId
) {
}
