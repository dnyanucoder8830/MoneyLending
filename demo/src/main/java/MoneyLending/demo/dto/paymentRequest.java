package MoneyLending.demo.dto;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class paymentRequest {
    private Long loanId;
    private Double amountPaid;
}
