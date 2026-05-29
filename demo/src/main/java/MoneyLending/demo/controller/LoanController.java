package MoneyLending.demo.controller;

import MoneyLending.demo.dto.LoanRequest;
import MoneyLending.demo.entity.Loan;
import MoneyLending.demo.service.LoanService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/loan")
public class LoanController {
    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }
    @PostMapping("/apply")
    public Loan applyLoan(
            @RequestBody LoanRequest request) {

        return loanService.applyLoan(request);
    }
    @GetMapping("/all")
    public List<Loan> getAllLoans() {

        return loanService.getAllLoans();
    }
    @GetMapping("/{id}")
    public Long getLoanById(
            @PathVariable Long id) {

        return loanService.getLoanById(id);
    }
    @PutMapping("/approve/{id}")
    public Loan approveLoan(
            @PathVariable Long id) {

        return loanService.approveLoan(id);
    }
    @PutMapping("/reject/{id}")
    public Loan rejectLoan(
            @PathVariable Long id) {

        return loanService.rejectLoan(id);
    }
}


