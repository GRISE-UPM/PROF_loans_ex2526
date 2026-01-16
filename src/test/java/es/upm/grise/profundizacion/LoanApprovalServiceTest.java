package es.upm.grise.profundizacion;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.LoanApprovalService.Applicant;
import es.upm.grise.profundizacion.LoanApprovalService.Decision;

public class LoanApprovalServiceTest {
    
    private final LoanApprovalService service = new LoanApprovalService();

    @Test
    void validate_nullApplicant_throwsNullPointerException() {
        Exception e = assertThrows(NullPointerException.class,
                () -> service.evaluateLoan(null, 0, 0));
        assertEquals("applicant cannot be null", e.getMessage());
    }

    @Test
    void validate_amountRequestedZero_throwsIllegalArgumentException() {
        Applicant applicant = new Applicant(0, 0, false, false);

        Exception e = assertThrows(IllegalArgumentException.class,
                () -> service.evaluateLoan(applicant, 0, 0));
        assertEquals("amountRequested must be > 0", e.getMessage());
    }

    @Test
    void validate_termMonthsBelowMinimum_throwsIllegalArgumentException() {
        Applicant applicant = new Applicant(0, 0, false, false);

        Exception e = assertThrows(IllegalArgumentException.class,
                () -> service.evaluateLoan(applicant, 1, 5));
        assertEquals("termMonths must be between 6 and 84", e.getMessage());
    }

    @Test
    void validate_termMonthsAboveMaximum_throwsIllegalArgumentException() {
        Applicant applicant = new Applicant(0, 0, false, false);

        Exception e = assertThrows(IllegalArgumentException.class,
                () -> service.evaluateLoan(applicant, 1, 90));
        assertEquals("termMonths must be between 6 and 84", e.getMessage());
    }

    @Test
    void validate_monthlyIncomeZero_throwsIllegalArgumentException() {
        Applicant applicant = new Applicant(0, 0, false, false);

        Exception e = assertThrows(IllegalArgumentException.class,
                () -> service.evaluateLoan(applicant, 1, 12));
        assertEquals("monthlyIncome must be > 0", e.getMessage());
    }

    @Test
    void validate_creditScoreNegative_throwsIllegalArgumentException() {
        Applicant applicant = new Applicant(1, -1, false, false);

        Exception e = assertThrows(IllegalArgumentException.class,
                () -> service.evaluateLoan(applicant, 1, 12));
        assertEquals("creditScore must be between 0 and 850", e.getMessage());
    }

    @Test
    void validate_creditScoreAboveMaximum_throwsIllegalArgumentException() {
        Applicant applicant = new Applicant(1, 900, false, false);

        Exception e = assertThrows(IllegalArgumentException.class,
                () -> service.evaluateLoan(applicant, 1, 12));
        assertEquals("creditScore must be between 0 and 850", e.getMessage());
    }

    @Test
    void evaluateLoan_scoreBelow500_returnsRejected() {
        Applicant applicant = new Applicant(1, 400, false, false);

        Decision decision = service.evaluateLoan(applicant, 1, 12);

        assertEquals(Decision.REJECTED, decision);
    }

    @Test
    void evaluateLoan_scoreBelow650_returnsManualReview() {
        Applicant applicant = new Applicant(2500, 500, false, false);

        Decision decision = service.evaluateLoan(applicant, 1, 12);

        assertEquals(Decision.MANUAL_REVIEW, decision);
    }

    @Test
    void evaluateLoan_scoreBelow650_incomeBelow2500_returnsRejected() {
        Applicant applicant = new Applicant(2400, 500, false, false);

        Decision decision = service.evaluateLoan(applicant, 1, 12);

        assertEquals(Decision.REJECTED, decision);
    }

    @Test
    void evaluateLoan_scoreBelow650_hasDefaults_returnsRejected() {
        Applicant applicant = new Applicant(2500, 500, true, false);

        Decision decision = service.evaluateLoan(applicant, 1, 12);

        assertEquals(Decision.REJECTED, decision);
    }

    @Test
    void evaluateLoan_amountRequestedBelowIncome_returnsApproved() {
        Applicant applicant = new Applicant(2500, 650, false, false);

        Decision decision = service.evaluateLoan(applicant, 1, 12);

        assertEquals(Decision.APPROVED, decision);
    }
    
    @Test
    void evaluateLoan_amountRequestedHigherIncome_returnsApproved() {
        Applicant applicant = new Applicant(2500, 650, false, false);

        Decision decision = service.evaluateLoan(applicant, 30000, 12);

        assertEquals(Decision.MANUAL_REVIEW, decision);
    }

    @Test
    void evaluateLoan_isVIP_scoreBelow600_returnManualReview() {
        Applicant applicant = new Applicant(2500, 500, false, true);

        Decision decision = service.evaluateLoan(applicant, 1, 12);

        assertEquals(Decision.MANUAL_REVIEW, decision);
    }

    @Test
    void evaluateLoan_isVIP_scoreHigher600_hasDefault_returnManualReview() {
        Applicant applicant = new Applicant(2500, 650, true, true);

        Decision decision = service.evaluateLoan(applicant, 30000, 12);

        assertEquals(Decision.MANUAL_REVIEW, decision);
    }

    @Test
    void evaluateLoan_isVIP_scoreHigher600_hasNotDefault_returnApproved() {
        Applicant applicant = new Applicant(2500, 650, false, true);

        Decision decision = service.evaluateLoan(applicant, 30000, 12);

        assertEquals(Decision.APPROVED, decision);
    }
}
