package co.com.crediya.dynamodb.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbAttribute;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;

import java.math.BigDecimal;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@DynamoDbBean
public class ReportEntity {
    private String metric;
    private BigDecimal value;

    @DynamoDbPartitionKey
    @DynamoDbAttribute("metrica")
    public String getMetric() {
        return this.metric;
    }

    @DynamoDbAttribute("valor")
    public BigDecimal getValue() {
        return this.value;
    }
}
