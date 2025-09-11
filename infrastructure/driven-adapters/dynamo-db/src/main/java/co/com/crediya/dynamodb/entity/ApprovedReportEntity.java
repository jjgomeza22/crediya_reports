package co.com.crediya.dynamodb.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbAttribute;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@DynamoDbBean
public class ApprovedReportEntity {
    private String metric;
    private int value;

    @DynamoDbPartitionKey
    @DynamoDbAttribute("metrica")
    public String getMetric() {
        return this.metric;
    }

    @DynamoDbAttribute("valor")
    public int getValue() {
        return this.value;
    }
}
