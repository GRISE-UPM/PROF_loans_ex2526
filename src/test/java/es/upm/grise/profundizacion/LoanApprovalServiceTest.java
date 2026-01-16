package es.upm.grise.profundizacion;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LoanApprovalServiceTest {
    
    private final LoanApprovalService service = new LoanApprovalService();

    @Test
    void caso_camino_basico_1() {
        assertThrows(NullPointerException.class, () -> service.evaluateLoan(null, 0, 0));
    }

    @Test
    void caso_camino_basico_2() {
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(0, 0, false, false);
        assertThrows(IllegalArgumentException.class, () -> service.evaluateLoan(applicant, 0, 0));
    }

    @Test
    void caso_camino_basico_3() {
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(0, 0, false, false);
        assertThrows(IllegalArgumentException.class, () -> service.evaluateLoan(applicant, 1, 0));
    }

    @Test
    void caso_camino_basico_4() {
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(0, 0, false, false);
        assertThrows(IllegalArgumentException.class, () -> service.evaluateLoan(applicant, 1, 10));
    }

    @Test
    void caso_camino_basico_5() {
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(1, 1000, false, false);
        assertThrows(IllegalArgumentException.class, () -> service.evaluateLoan(applicant, 1, 10));
    }

    @Test
    void caso_camino_basico_6() {
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(1, 0, false, false);
        assertEquals(LoanApprovalService.Decision.REJECTED, service.evaluateLoan(applicant, 1, 10));
    }

    @Test
    void caso_camino_basico_7() {
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(2500, 500, false, false);
        assertEquals(LoanApprovalService.Decision.MANUAL_REVIEW, service.evaluateLoan(applicant, 1, 10));
    }

    @Test
    void caso_camino_basico_8() {
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(1, 500, false, false);
        assertEquals(LoanApprovalService.Decision.REJECTED, service.evaluateLoan(applicant, 1, 10));
    }

    @Test
    void caso_camino_basico_9() {
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(1, 650, false, false);
        assertEquals(LoanApprovalService.Decision.APPROVED, service.evaluateLoan(applicant, 1, 10));
    }

    @Test
    void caso_camino_basico_10() {
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(1, 650, false, false);
        assertEquals(LoanApprovalService.Decision.MANUAL_REVIEW, service.evaluateLoan(applicant, 10, 10));
    }

    
}
