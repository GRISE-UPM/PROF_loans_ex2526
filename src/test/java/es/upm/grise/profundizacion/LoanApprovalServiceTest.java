package es.upm.grise.profundizacion;


import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.LoanApprovalService.Applicant;
import es.upm.grise.profundizacion.LoanApprovalService.Decision;

public class LoanApprovalServiceTest {
    
    private final LoanApprovalService service = new LoanApprovalService();

    Applicant applicant;
    //public record Applicant(int monthlyIncome, int creditScore, boolean hasRecentDefaults, boolean isVip) { }

    @Test
    void TODO_caso_camino_basico_1() {
        applicant = new Applicant(1000, 400, false, false);
        assertEquals(Decision.REJECTED, service.evaluateLoan(applicant, 1000, 12));
    }

    @Test
    void TODO_caso_camino_basico_2() {
        applicant = new Applicant(3000, 625, false, true);
        assertEquals(Decision.APPROVED, service.evaluateLoan(applicant, 3000, 6));
    }   
    
    @Test
    void TODO_caso_camino_basico_3() {
        applicant = new Applicant(1500, 550, false, true);
        assertEquals(Decision.REJECTED, service.evaluateLoan(applicant, 3500, 12));
    }
    
    @Test
    void TODO_caso_camino_basico_4() {
        applicant = new Applicant(1500, 800, false, true);
        assertEquals(Decision.APPROVED, service.evaluateLoan(applicant, 11999, 24));
    }
    
    @Test
    void TODO_caso_camino_basico_5() {
        applicant = new Applicant(1500, 800, true, true);
        assertEquals(Decision.MANUAL_REVIEW, service.evaluateLoan(applicant, 12001, 24));
    }
    
}
