package es.upm.grise.profundizacion;

import static org.junit.jupiter.api.Assertions.fail;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.LoanApprovalService.Applicant;
import es.upm.grise.profundizacion.LoanApprovalService.Decision;

import org.junit.jupiter.api.BeforeEach;

public class LoanApprovalServiceTest {
    
    private final LoanApprovalService service = new LoanApprovalService();
    private Applicant createApplicant(int income, int score, boolean defaults, boolean vip) {
        return new Applicant(income, score, defaults, vip);
    }

    @Test
    void test_score_below_500_reject() {
        Applicant applicant = createApplicant(1000, 499, false, false);
        Decision result = service.evaluateLoan(applicant, 1000, 12);
        assertEquals(Decision.REJECTED, result);
    }

    @Test
    void test_score_mid_low_income_reject() {
        Applicant applicant = createApplicant(2499, 600, false, false);
        Decision result = service.evaluateLoan(applicant, 1000, 12);
        assertEquals(Decision.REJECTED, result);
    }

    @Test
    void test_score_mid_has_defaults_reject() {
        Applicant applicant = createApplicant(3000, 600, true, false);

        Decision result = service.evaluateLoan(applicant, 1000, 12);

        assertEquals(Decision.REJECTED, result);
    }
    
    @Test
    void test_score_mid_clean_record_manual() {
        Applicant applicant = createApplicant(3000, 600, false, false);
        Decision result = service.evaluateLoan(applicant, 1000, 12);
        assertEquals(Decision.MANUAL_REVIEW, result);
    }

    @Test
    void test_score_high_amount_safe_approve() {
        Applicant applicant = createApplicant(1000, 650, false, false);  
        Decision result = service.evaluateLoan(applicant, 8000, 12);
        assertEquals(Decision.APPROVED, result);
    }

    @Test
    void test_score_high_amount_risky_manual() {
        Applicant applicant = createApplicant(1000, 650, false, false);        
        Decision result = service.evaluateLoan(applicant, 8001, 12);
        assertEquals(Decision.MANUAL_REVIEW, result);
    }

    @Test
    void test_vip_upgrade_to_approved() {
        Applicant applicant = createApplicant(3000, 600, false, true);
        Decision result = service.evaluateLoan(applicant, 1000, 12);
        assertEquals(Decision.APPROVED, result);
    }
    
    @Test
    void test_vip_but_low_score_manual() {
        Applicant applicant = createApplicant(3000, 550, false, true);
        Decision result = service.evaluateLoan(applicant, 1000, 12);
        assertEquals(Decision.MANUAL_REVIEW, result);
    }
}
