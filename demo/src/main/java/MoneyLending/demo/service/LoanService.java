package MoneyLending.demo.service;

import MoneyLending.demo.dto.LoanRequest;
import MoneyLending.demo.entity.LoanStatus;
import MoneyLending.demo.entity.User;
import MoneyLending.demo.repository.LoanRepository;
import MoneyLending.demo.repository.UserRepository;
import org.springframework.stereotype.Service;
import MoneyLending.demo.entity.Loan;
import java.util.List;

@Service
public class LoanService {

    private final LoanRepository loanRepository;
    private final UserRepository userRepository;

    public LoanService(LoanRepository loanRepository,
                       UserRepository userRepository) {
        this.loanRepository = loanRepository;
        this.userRepository = userRepository;
    }

        public Loan applyLoan(LoanRequest request) {

            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() ->
                            new RuntimeException("User not found"));

            Loan loan = new Loan();

            loan.setAmount(request.getAmount());

            loan.setInterestRate(
                    request.getInterestRate());

            loan.setDurationMonths(
                    request.getDurationMonths());

            double emi = calculateEMI(
                    request.getAmount(),
                    request.getInterestRate(),
                    request.getDurationMonths()
            );

            loan.setEmi(emi);

            loan.setStatus(LoanStatus.PENDING);

            loan.setUser(user);

            return loanRepository.save(loan);
        }
    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
    }
    public Long getLoanById(Long id) {

        return loanRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Loan not found")).getId();
    }
    public Loan approveLoan(Long id) {

        Loan loan = loanRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Loan not found"));

        loan.setStatus(LoanStatus.APPROVED);

        return loanRepository.save(loan);
    }
    public Loan rejectLoan(Long id) {

        Loan loan = loanRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Loan not found"));

        loan.setStatus(LoanStatus.REJECTED);

        return loanRepository.save(loan);
    }
    private double calculateEMI(double principal,
                                double annualRate,
                                int months) {

        double monthlyRate = annualRate / 12 / 100;

        return (principal * monthlyRate *
                Math.pow(1 + monthlyRate, months))
                /
                (Math.pow(1 + monthlyRate, months) - 1);
    }

}
