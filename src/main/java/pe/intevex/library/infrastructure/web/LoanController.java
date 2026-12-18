package pe.intevex.library.infrastructure.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.intevex.library.application.LoanService;
import pe.intevex.library.domain.Loan;
import pe.intevex.library.infrastructure.web.dto.CreateLoanRequest;
import pe.intevex.library.infrastructure.web.dto.LoanResponse;

import java.net.URI;

@RestController
@RequestMapping("/loans")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping
    public ResponseEntity<LoanResponse> create(@Valid @RequestBody CreateLoanRequest request) {
        Loan loan = loanService.create(request.memberId(), request.isbn());
        return ResponseEntity
                .created(URI.create("/loans/" + loan.getId()))
                .body(LoanResponse.from(loan));
    }

    @GetMapping("/{id}")
    public LoanResponse findById(@PathVariable String id) {
        return LoanResponse.from(loanService.getById(id));
    }

    /** Devolver es una acción del negocio: POST a una sub-ruta, no un PUT con el estado. */
    @PostMapping("/{id}/return")
    public LoanResponse returnLoan(@PathVariable String id) {
        return LoanResponse.from(loanService.returnLoan(id));
    }
}
