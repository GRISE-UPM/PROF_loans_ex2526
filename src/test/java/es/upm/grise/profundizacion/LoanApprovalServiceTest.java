package es.upm.grise.profundizacion;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LoanApprovalServiceTest {
    
    private final LoanApprovalService service = new LoanApprovalService();

    @Test
    void TODO_caso_camino_basico_1() {
        LoanApprovalService service = new LoanApprovalService();
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(900, 499, false, false);
        int amountRequested = 900;
        int termMonths = 8;

        assertEquals(LoanApprovalService.Decision.REJECTED, service.evaluateLoan(applicant, amountRequested, termMonths));
    }

    @Test
    void TODO_caso_camino_basico_2() {
        LoanApprovalService service = new LoanApprovalService();
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(900, 649, false, false);
        int amountRequested = 9000;
        int termMonths = 8;

        assertEquals(LoanApprovalService.Decision.REJECTED, service.evaluateLoan(applicant, amountRequested, termMonths));
    }
    @Test
    void TODO_caso_camino_basico_3() {
        LoanApprovalService service = new LoanApprovalService();
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(2501, 649, false, false);
        int amountRequested = 900;
        int termMonths = 8;

        assertEquals(LoanApprovalService.Decision.MANUAL_REVIEW, service.evaluateLoan(applicant, amountRequested, termMonths));
    }

    @Test
    void TODO_caso_camino_basico_4() {
        LoanApprovalService service = new LoanApprovalService();
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(900, 651, false, false);
        int amountRequested = 9000;
        int termMonths = 8;

        assertEquals(LoanApprovalService.Decision.MANUAL_REVIEW, service.evaluateLoan(applicant, amountRequested, termMonths));
    }

    @Test
    void TODO_caso_camino_basico_5() {
        LoanApprovalService service = new LoanApprovalService();
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(900, 650, false, false);
        int amountRequested = 900;
        int termMonths = 8;

        assertEquals(LoanApprovalService.Decision.APPROVED, service.evaluateLoan(applicant, amountRequested, termMonths));
    }

    @Test
    void TODO_caso_camino_basico_6() {
        LoanApprovalService service = new LoanApprovalService();
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(900, 651, false, true);
        int amountRequested = 9000;
        int termMonths = 8;

        assertEquals(LoanApprovalService.Decision.APPROVED, service.evaluateLoan(applicant, amountRequested, termMonths));
    }



    }

    

