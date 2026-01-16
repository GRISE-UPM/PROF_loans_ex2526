package es.upm.grise.profundizacion;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.LoanApprovalService.Applicant;
import es.upm.grise.profundizacion.LoanApprovalService.Decision;

public class LoanApprovalServiceTest {
    
    private final LoanApprovalService service = new LoanApprovalService();

    Applicant applicant;
    //public record Applicant(int monthlyIncome, int creditScore, boolean hasRecentDefaults, boolean isVip) { }

    @Test
    void caso_camino_basico_1() {
        applicant = new Applicant(1000, 400, false, false);
        assertEquals(Decision.REJECTED, service.evaluateLoan(applicant, 1000, 12));
    }

    @Test
    void caso_camino_basico_2() {
        applicant = new Applicant(3000, 625, false, true);
        assertEquals(Decision.APPROVED, service.evaluateLoan(applicant, 3000, 6));
    }   
    
    @Test
    void caso_camino_basico_3() {
        applicant = new Applicant(2500, 550, true, true);
        assertEquals(Decision.REJECTED, service.evaluateLoan(applicant, 3500, 12));
    }
    
    @Test
    void caso_camino_basico_4() {
        applicant = new Applicant(1500, 800, false, true);
        assertEquals(Decision.APPROVED, service.evaluateLoan(applicant, 11999, 24));
    }
    
    @Test
    void caso_camino_basico_5() {
        applicant = new Applicant(1500, 651, true, false);
        assertEquals(Decision.MANUAL_REVIEW, service.evaluateLoan(applicant, 12001, 24));
    }

    @Test
    void manual_review_test() {
        applicant = new Applicant(3000, 575, false, true);
        assertEquals(Decision.MANUAL_REVIEW, service.evaluateLoan(applicant, 3000, 6));
    }

    @Test
    void validate_error_negative_amountRequested() {
        applicant = new Applicant(1500, 700, false, true);
        assertThrows(IllegalArgumentException.class, 
            () -> service.evaluateLoan(applicant, -1000, 24));
    }

    @Test
    void validate_error_low_termMonths() {
        applicant = new Applicant(2000, 750, false, true);
        assertThrows(IllegalArgumentException.class, 
            () -> service.evaluateLoan(applicant, 3000, 3));
    }

    @Test
    void validate_error_high_termMonths() {
        applicant = new Applicant(2000, 700, false, true);
        assertThrows(IllegalArgumentException.class, 
            () -> service.evaluateLoan(applicant, 3000, 120));
    }
    @Test
    void validate_error_negative_Income() {
        applicant = new Applicant(-1000, 300, true, false);
        assertThrows(IllegalArgumentException.class, 
            () -> service.evaluateLoan(applicant, 5000, 30));
    }

    @Test
    void validate_error_negative_CreditScore() {
        applicant = new Applicant(5000, -500, false, false);
        assertThrows(IllegalArgumentException.class, 
            () -> service.evaluateLoan(applicant, 6000, 34));
    }

    @Test
    void validate_error_hhigh_CreditScore() {
        applicant = new Applicant(3000, 851, false, false);
        assertThrows(IllegalArgumentException.class, 
            () -> service.evaluateLoan(applicant, 3500, 28));
    }

}
