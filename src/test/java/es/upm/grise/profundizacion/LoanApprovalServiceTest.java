package es.upm.grise.profundizacion;

import static org.junit.jupiter.api.Assertions.fail;

import java.beans.Transient;
import static org.junit.jupiter.api.Assertions.*;


import org.junit.jupiter.api.Test;

public class LoanApprovalServiceTest {
    
    private final LoanApprovalService service = new LoanApprovalService();

    /*
        Definición de nodos

        Nodo 1: Validar parámetros 
        Nodo 2: obtener variables
        Nodo 3: La puntuación crediticia (score) es < 500
        Nodo 4: La decisión del préstamo es rechazado por nodo 3 
        Nodo 5: La puntuación crediticia (score) es > 500 y < 650
        Nodo 6: ingreso mensual >=2500 y no tiene impagos
        Nodo 7: La decision del prestamo es revisar manualmente por nodo 6
        Nodo 8: ingreso mensual < 2500 o tiene impago o ambas 
        Nodo 9: La decision del prestamo es rechazada por nodo 8
        Nodo 11: La cantidad solicitada es < al ingreso * 8
        Nodo 12: La decision del prestamo es aprobada
        Nodo 13: La cantidad solicitada es > al ingreso * 8
        Nodo 14: La decision del prestamo es revisar manualmente por nodo 13
        Nodo 15: es vip + score >= 600 + no tiene impagos
        Nodo 16: La decision del prestamo es aprobada 
            
    */

    // nodo 4
    @Test
    void testScoreMenor500Rechazado() {
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(3000, 400, false, false);
        assertEquals(LoanApprovalService.Decision.REJECTED, service.evaluateLoan(applicant, 10000, 12));
    }

    // nodo 7
    @Test
    void testScoreMayor500yMenor650Revision() {
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(3000, 550, false, false);
        assertEquals(LoanApprovalService.Decision.MANUAL_REVIEW, service.evaluateLoan(applicant, 10000, 12));
    }

    // nodo 9 (rechazado por impago)
    @Test
    void testScoreMayor500yMenor650RechazadoImpago() {
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(3000, 550, true, false);
        assertEquals(LoanApprovalService.Decision.REJECTED, service.evaluateLoan(applicant, 10000, 12));
    }

    // nodo 9 (rechazado por ingreso mensual inferior)
    @Test
    void testScoreMayor500yMenor650RechazadoSueldo() {
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(2000, 550, false, false);
        assertEquals(LoanApprovalService.Decision.REJECTED, service.evaluateLoan(applicant, 10000, 12));
    }

    // nodo 13
    @Test
    void testScoreMayor650Aprobado() {
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(3000, 700, false, false);
        assertEquals(LoanApprovalService.Decision.APPROVED, service.evaluateLoan(applicant, 100, 12));
    }

    // nodo 14
    @Test
    void testScoreMayor650Revision() {
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(3000, 700, false, false);
        assertEquals(LoanApprovalService.Decision.MANUAL_REVIEW, service.evaluateLoan(applicant, 100000, 12));
    }


    // Nodo 1 (entradas invalidas)
    @Test
    void testInvalidoParametro() {
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(3000, 620, false, false);
        assertThrows(IllegalArgumentException.class, () -> service.evaluateLoan(applicant, -1000, 12));
    }

    // Nodo 17
    @Test
    void testDeRevisionaAprobado(){
        LoanApprovalService.Applicant applicant = new LoanApprovalService.Applicant(3000, 620, false, true);
        assertEquals(LoanApprovalService.Decision.APPROVED, service.evaluateLoan(applicant, 10000, 12));
    }


}
