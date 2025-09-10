package co.com.crediya.dynamodb.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@DynamoDbBean
public class ApprovedReportEntity {
    private String metric;
    private int value;

    @DynamoDbPartitionKey
    public String getMetric() {
        return metric;
    }
}
