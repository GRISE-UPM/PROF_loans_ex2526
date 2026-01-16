package es.upm.grise.profundizacion;

import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.LoanApprovalService.Applicant;

public class LoanApprovalServiceTest {
    
    private final LoanApprovalService service = new LoanApprovalService();

    // 1-2-3-4-5-6-7-9-14-16-17-18-22
    @Test
    public void camino_1(){
        Applicant applicant = new Applicant(1000, 700, false, false);
        LoanApprovalService.Decision decision = service.evaluateLoan(applicant, 10000, 12);
        assert(decision == LoanApprovalService.Decision.MANUAL_REVIEW);
    }

    // 1-2-3-4-5-6-7-9-14-16-17-18-19-20-22
    @Test
    public void camino_2(){
        Applicant applicant = new Applicant(1000, 700, true, true);
        LoanApprovalService.Decision decision = service.evaluateLoan(applicant, 10000, 12);
        assert(decision == LoanApprovalService.Decision.MANUAL_REVIEW);
    }

    // 1-2-3-4-5-6-7-9-14-16-17-18-19-20-21-22
    @Test
    public void camino_3(){
        Applicant applicant = new Applicant(1000, 700, false, true);
        LoanApprovalService.Decision decision = service.evaluateLoan(applicant, 10000, 12);
        assert(decision == LoanApprovalService.Decision.APPROVED);
    }

    // 1-2-3-4-5-6-7-9-14-15-17-22
    @Test
    public void camino_4(){
        Applicant applicant = new Applicant(1000, 700, true, true);
        LoanApprovalService.Decision decision = service.evaluateLoan(applicant, 7000, 12);
        assert(decision == LoanApprovalService.Decision.APPROVED);
    }

    // 1-2-3-4-5-6-7-9-10-13-17-22
    @Test
    public void camino_5(){
        Applicant applicant = new Applicant(1000, 640, true, true);
        LoanApprovalService.Decision decision = service.evaluateLoan(applicant, 7000, 12);
        assert(decision == LoanApprovalService.Decision.REJECTED);
    }

    // 1-2-3-4-5-6-7-9-10-11-13-17-22
    @Test
    public void camino_6(){
        Applicant applicant = new Applicant(2600, 640, true, true);
        LoanApprovalService.Decision decision = service.evaluateLoan(applicant, 7000, 12);
        assert(decision == LoanApprovalService.Decision.REJECTED);
    }

    // 1-2-3-4-5-6-7-9-10-11-12-17-18-22
    @Test
    public void camino_7(){
        Applicant applicant = new Applicant(2600, 640, false, false);
        LoanApprovalService.Decision decision = service.evaluateLoan(applicant, 7000, 12);
        assert(decision == LoanApprovalService.Decision.MANUAL_REVIEW);
    }

    // 1-2-3-4-5-6-7-9-10-11-12-17-18-19-22
    @Test
    public void camino_8(){
        Applicant applicant = new Applicant(2600, 590, false, true);
        LoanApprovalService.Decision decision = service.evaluateLoan(applicant, 7000, 12);
        assert(decision == LoanApprovalService.Decision.MANUAL_REVIEW);
    }

    // 1-2-3-4-5-6-7-9-10-11-12-17-18-19-20-21-22
    @Test
    public void camino_9(){
        Applicant applicant = new Applicant(2600, 610, false, true);
        LoanApprovalService.Decision decision = service.evaluateLoan(applicant, 7000, 12);
        assert(decision == LoanApprovalService.Decision.APPROVED);
    }

    // 1-2-3-4-5-6-7-8-17-22
    @Test
    public void camino_10(){
        Applicant applicant = new Applicant(2600, 400, false, true);
        LoanApprovalService.Decision decision = service.evaluateLoan(applicant, 7000, 12);
        assert(decision == LoanApprovalService.Decision.REJECTED);
    }
}
