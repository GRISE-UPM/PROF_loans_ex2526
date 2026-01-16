package es.upm.grise.profundizacion;

import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class LoanApprovalServiceTest {

    private final LoanApprovalService service = new LoanApprovalService();

    @Test
    void decision_REJECTED_cuando_score_menor_500() {
        LoanApprovalService.Applicant applicant =
                new LoanApprovalService.Applicant(3000, 499, false, false);

        LoanApprovalService.Decision decision = service.evaluateLoan(applicant, 1000, 12);

        assertEquals(LoanApprovalService.Decision.REJECTED, decision);
    }

    @Test
    void decision_MANUAL_REVIEW_cuando_score_entre_500_649_income_alto_y_sin_impagos_no_vip() {
        LoanApprovalService.Applicant applicant =
                new LoanApprovalService.Applicant(2500, 600, false, false);

        LoanApprovalService.Decision decision = service.evaluateLoan(applicant, 10000, 24);

        assertEquals(LoanApprovalService.Decision.MANUAL_REVIEW, decision);
    }

    @Test
    void decision_REJECTED_cuando_score_entre_500_649_income_bajo_aunque_sin_impagos() {
        LoanApprovalService.Applicant applicant =
                new LoanApprovalService.Applicant(2499, 600, false, false);

        LoanApprovalService.Decision decision = service.evaluateLoan(applicant, 10000, 24);

        assertEquals(LoanApprovalService.Decision.REJECTED, decision);
    }

    @Test
    void decision_REJECTED_cuando_score_entre_500_649_con_impagos_aunque_income_alto() {
        LoanApprovalService.Applicant applicant =
                new LoanApprovalService.Applicant(4000, 600, true, false);

        LoanApprovalService.Decision decision = service.evaluateLoan(applicant, 10000, 24);

        assertEquals(LoanApprovalService.Decision.REJECTED, decision);
    }

    @Test
    void decision_APPROVED_cuando_score_mayor_igual_650_y_amount_menor_igual_income_por_8() {
        LoanApprovalService.Applicant applicant =
                new LoanApprovalService.Applicant(3000, 650, true, false);

        int amountRequested = 3000 * 8;

        LoanApprovalService.Decision decision = service.evaluateLoan(applicant, amountRequested, 36);

        assertEquals(LoanApprovalService.Decision.APPROVED, decision);
    }

    @Test
    void decision_MANUAL_REVIEW_cuando_score_mayor_igual_650_y_amount_mayor_income_por_8() {
        LoanApprovalService.Applicant applicant =
                new LoanApprovalService.Applicant(3000, 700, true, false);

        int amountRequested = 3000 * 8 + 1;

        LoanApprovalService.Decision decision = service.evaluateLoan(applicant, amountRequested, 36);

        assertEquals(LoanApprovalService.Decision.MANUAL_REVIEW, decision);
    }

    @Test
    void decision_se_eleva_a_APPROVED_cuando_estaba_en_MANUAL_REVIEW_y_es_vip_score_mayor_igual_600_y_sin_impagos() {
        LoanApprovalService.Applicant applicant =
                new LoanApprovalService.Applicant(2500, 600, false, true);

        LoanApprovalService.Decision decision = service.evaluateLoan(applicant, 10000, 24);

        assertEquals(LoanApprovalService.Decision.APPROVED, decision);
    }
}

