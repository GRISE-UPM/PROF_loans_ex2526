package es.upm.grise.profundizacion;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LoanApprovalServiceTest {
    
    private final LoanApprovalService service = new LoanApprovalService();

    @Test
    void TODO_caso_camino_basico_1() {
        // TODO: completar
        //fail("TODO");
    }

    @Test
    void scoreTooLow(){ //CAMINO BASICO 1
        LoanApprovalService.Decision expectedDecision = LoanApprovalService.Decision.REJECTED;
        int monthlyIncome=1;
        int creditScore=400;
        boolean hasRecentDefaults=true;
        boolean isVip=true;
        int amountRequested = 100;
        int termMonths = 50;
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(
                monthlyIncome,
                creditScore,
                hasRecentDefaults,
                isVip
        );
        assertEquals(expectedDecision, service.evaluateLoan(applicant, amountRequested, termMonths));
    }

    @Test
    void incomeTooLow(){ //CAMINO BASICO 2
        LoanApprovalService.Decision expectedDecision = LoanApprovalService.Decision.REJECTED;
        int monthlyIncome=1;
        int creditScore=550;
        boolean hasRecentDefaults=true;
        boolean isVip=true;
        int amountRequested = 100;
        int termMonths = 50;
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(
                monthlyIncome,
                creditScore,
                hasRecentDefaults,
                isVip
        );
        assertEquals(expectedDecision, service.evaluateLoan(applicant, amountRequested, termMonths));
    }

    @Test
    void hasDefaultsWithMediumScore(){ //CAMINO BASICO 3
        LoanApprovalService.Decision expectedDecision = LoanApprovalService.Decision.REJECTED;
        int monthlyIncome=3000;
        int creditScore=400;
        boolean hasRecentDefaults=true;
        boolean isVip=true;
        int amountRequested = 100;
        int termMonths = 50;
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(
                monthlyIncome,
                creditScore,
                hasRecentDefaults,
                isVip
        );
        assertEquals(expectedDecision, service.evaluateLoan(applicant, amountRequested, termMonths));
    }

    @Test
    void hasHighScoreAndAmmountIsValid(){ //CAMINO BASICO 4
        LoanApprovalService.Decision expectedDecision = LoanApprovalService.Decision.APPROVED;
        int monthlyIncome=6000;
        int creditScore=700;
        boolean hasRecentDefaults=true;
        boolean isVip=true;
        int amountRequested = 40000;
        int termMonths = 50;
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(
                monthlyIncome,
                creditScore,
                hasRecentDefaults,
                isVip
        );
        assertEquals(expectedDecision, service.evaluateLoan(applicant, amountRequested, termMonths));
    }

    @Test
    void manualReviewIsNotVIP(){ //CAMINO BASICO 5
        LoanApprovalService.Decision expectedDecision = LoanApprovalService.Decision.MANUAL_REVIEW;
        int monthlyIncome=3000;
        int creditScore=600;
        boolean hasRecentDefaults=false;
        boolean isVip=false;
        int amountRequested = 100;
        int termMonths = 50;
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(
                monthlyIncome,
                creditScore,
                hasRecentDefaults,
                isVip
        );
        assertEquals(expectedDecision, service.evaluateLoan(applicant, amountRequested, termMonths));
    }

    @Test
    void manualReviewScoreTooLow(){ //CAMINO BASICO 6
        LoanApprovalService.Decision expectedDecision = LoanApprovalService.Decision.MANUAL_REVIEW;
        int monthlyIncome=3000;
        int creditScore=580;
        boolean hasRecentDefaults=false;
        boolean isVip=true;
        int amountRequested = 100;
        int termMonths = 50;
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(
                monthlyIncome,
                creditScore,
                hasRecentDefaults,
                isVip
        );
        assertEquals(expectedDecision, service.evaluateLoan(applicant, amountRequested, termMonths));
    }

    @Test
    void amountRequestedTooHighAndHasDefaults(){ //CAMINO BASICO 7
        LoanApprovalService.Decision expectedDecision = LoanApprovalService.Decision.MANUAL_REVIEW;
        int monthlyIncome=3000;
        int creditScore=670;
        boolean hasRecentDefaults=true;
        boolean isVip=true;
        int amountRequested = 30000;
        int termMonths = 50;
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(
                monthlyIncome,
                creditScore,
                hasRecentDefaults,
                isVip
        );
        assertEquals(expectedDecision, service.evaluateLoan(applicant, amountRequested, termMonths));
    }

    @Test
    void autoAcceptManualReviewHighScore(){ //CAMINO BASICO 8
        LoanApprovalService.Decision expectedDecision = LoanApprovalService.Decision.APPROVED;
        int monthlyIncome=3000;
        int creditScore=670;
        boolean hasRecentDefaults=false;
        boolean isVip=true;
        int amountRequested = 30000;
        int termMonths = 50;
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(
                monthlyIncome,
                creditScore,
                hasRecentDefaults,
                isVip
        );
        assertEquals(expectedDecision, service.evaluateLoan(applicant, amountRequested, termMonths));
    }

    @Test
    void autoAcceptManualReviewLowScore(){ //CAMINO BASICO 9
        LoanApprovalService.Decision expectedDecision = LoanApprovalService.Decision.APPROVED;
        int monthlyIncome=3000;
        int creditScore=620;
        boolean hasRecentDefaults=false;
        boolean isVip=true;
        int amountRequested = 30000;
        int termMonths = 50;
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(
                monthlyIncome,
                creditScore,
                hasRecentDefaults,
                isVip
        );
        assertEquals(expectedDecision, service.evaluateLoan(applicant, amountRequested, termMonths));
    }

    @Test
    void invalidRequestedAmount(){ //CAMINO BASICO 10
        LoanApprovalService.Decision expectedDecision = LoanApprovalService.Decision.APPROVED;
        int monthlyIncome=3000;
        int creditScore=620;
        boolean hasRecentDefaults=false;
        boolean isVip=true;
        int amountRequested = -30000;
        int termMonths = 50;
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(
                monthlyIncome,
                creditScore,
                hasRecentDefaults,
                isVip
        );
        assertThrows(IllegalArgumentException.class, () -> service.evaluateLoan(applicant, amountRequested, termMonths));
    }

    @Test
    void termMonthsLowValue(){ //CAMINO BASICO 11
        LoanApprovalService.Decision expectedDecision = LoanApprovalService.Decision.APPROVED;
        int monthlyIncome=3000;
        int creditScore=620;
        boolean hasRecentDefaults=false;
        boolean isVip=true;
        int amountRequested = 30000;
        int termMonths = 2;
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(
                monthlyIncome,
                creditScore,
                hasRecentDefaults,
                isVip
        );
        assertThrows(IllegalArgumentException.class, () -> service.evaluateLoan(applicant, amountRequested, termMonths));
    }

    @Test
    void termMonthsHighValue(){ //CAMINO BASICO 12
        LoanApprovalService.Decision expectedDecision = LoanApprovalService.Decision.APPROVED;
        int monthlyIncome=3000;
        int creditScore=620;
        boolean hasRecentDefaults=false;
        boolean isVip=true;
        int amountRequested = 30000;
        int termMonths = 85;
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(
                monthlyIncome,
                creditScore,
                hasRecentDefaults,
                isVip
        );
        assertThrows(IllegalArgumentException.class, () -> service.evaluateLoan(applicant, amountRequested, termMonths));
    }

    @Test
    void invalidIncome(){ //CAMINO BASICO 13
        LoanApprovalService.Decision expectedDecision = LoanApprovalService.Decision.APPROVED;
        int monthlyIncome=-3000;
        int creditScore=620;
        boolean hasRecentDefaults=false;
        boolean isVip=true;
        int amountRequested = 30000;
        int termMonths = 10;
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(
                monthlyIncome,
                creditScore,
                hasRecentDefaults,
                isVip
        );
        assertThrows(IllegalArgumentException.class, () -> service.evaluateLoan(applicant, amountRequested, termMonths));
    }

    @Test
    void invalidScoreLow(){ //CAMINO BASICO 14
        LoanApprovalService.Decision expectedDecision = LoanApprovalService.Decision.APPROVED;
        int monthlyIncome=3000;
        int creditScore=-620;
        boolean hasRecentDefaults=false;
        boolean isVip=true;
        int amountRequested = 30000;
        int termMonths = 10;
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(
                monthlyIncome,
                creditScore,
                hasRecentDefaults,
                isVip
        );
        assertThrows(IllegalArgumentException.class, () -> service.evaluateLoan(applicant, amountRequested, termMonths));
    }

    @Test
    void invalidScoreHigh(){ //CAMINO BASICO 15
        LoanApprovalService.Decision expectedDecision = LoanApprovalService.Decision.APPROVED;
        int monthlyIncome=3000;
        int creditScore=851;
        boolean hasRecentDefaults=false;
        boolean isVip=true;
        int amountRequested = 30000;
        int termMonths = 10;
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(
                monthlyIncome,
                creditScore,
                hasRecentDefaults,
                isVip
        );
        assertThrows(IllegalArgumentException.class, () -> service.evaluateLoan(applicant, amountRequested, termMonths));
    }





}
