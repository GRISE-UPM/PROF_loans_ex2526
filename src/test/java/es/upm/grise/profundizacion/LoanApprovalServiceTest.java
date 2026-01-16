package es.upm.grise.profundizacion;

import static org.junit.jupiter.api.Assertions.fail;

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

   

}
