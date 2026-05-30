package MoneyLending.demo.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
@Getter
@Setter
@Entity
@Table(name="payments")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Double amountPaid;
    private LocalDate paymentDate;
    @ManyToOne
    @JoinColumn(name = "loan_id")
    private Loan loan;
}
