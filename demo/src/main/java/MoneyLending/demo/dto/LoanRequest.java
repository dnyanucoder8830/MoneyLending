package MoneyLending.demo.dto;
import lombok.Data;

@Data
public class LoanRequest {

    private Double amount;

    private Double interestRate;

    private Integer durationMonths;

    private Long userId;
}