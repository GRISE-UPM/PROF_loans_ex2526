package es.upm.grise.profundizacion;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;

public class LoanApprovalServiceTest {
    
    private final LoanApprovalService service = new LoanApprovalService();

    @Test
    void camino_1_2_3_12_17() {
        var a = new LoanApprovalService.Applicant(2000, 400, false, false);
        assertEquals(LoanApprovalService.Decision.REJECTED,
                service.evaluateLoan(a, 10000, 12));
    }
    @Test
    void camino_1_2_4_5_8_12_17() {
        var a = new LoanApprovalService.Applicant(2000, 600, false, false);
        assertEquals(LoanApprovalService.Decision.REJECTED,
                service.evaluateLoan(a, 10000, 12));
    }
    @Test
    void camino_1_2_4_5_6_8_12_17() {
        var a = new LoanApprovalService.Applicant(3000, 600, true, false);
        assertEquals(LoanApprovalService.Decision.REJECTED,
                service.evaluateLoan(a, 10000, 12));
    }
    @Test
    void camino_1_2_4_5_6_7_12_17() {
        var a = new LoanApprovalService.Applicant(3000, 600, false, false);
        assertEquals(LoanApprovalService.Decision.MANUAL_REVIEW,
                service.evaluateLoan(a, 10000, 12));
    }
    @Test
    void camino_1_2_4_9_10_12_17() {
        var a = new LoanApprovalService.Applicant(3000, 700, false, false);
        assertEquals(LoanApprovalService.Decision.APPROVED,
                service.evaluateLoan(a, 20000, 12));
    }
    @Test
    void camino_1_2_4_9_11_12_17() {
        var a = new LoanApprovalService.Applicant(3000, 700, false, false);
        assertEquals(LoanApprovalService.Decision.MANUAL_REVIEW,
                service.evaluateLoan(a, 30000, 12));
    }
    @Test
    void camino_1_2_3_12_13_17() {
        var a = new LoanApprovalService.Applicant(2000, 400, false, true);
        assertEquals(LoanApprovalService.Decision.REJECTED,
                service.evaluateLoan(a, 10000, 12));
    }
    @Test
    void camino_1_2_3_12_13_14_17() {
        var a = new LoanApprovalService.Applicant(2000, 400, false, true);
        assertEquals(LoanApprovalService.Decision.REJECTED,
                service.evaluateLoan(a, 10000, 12));
    }
    @Test
    void camino_1_2_3_12_13_14_15_17() {
        var a = new LoanApprovalService.Applicant(2000, 550, false, true);
        assertEquals(LoanApprovalService.Decision.REJECTED,
                service.evaluateLoan(a, 10000, 12));
    }
    @Test
    void camino_1_2_3_12_13_14_15_16_17() {
        var a = new LoanApprovalService.Applicant(2000, 550, false, true);
        assertEquals(LoanApprovalService.Decision.REJECTED,
                service.evaluateLoan(a, 10000, 12));
    }
    
}
