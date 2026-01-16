package es.upm.grise.profundizacion;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

class LoanApprovalServiceTest {

    private final LoanApprovalService service = new LoanApprovalService();

    @ParameterizedTest(name = "{index} - {0}")
    @MethodSource("proveerCasosDeNegocio")
    void testLogicaNegocio(String descripcion, int score, int income, boolean hasDefaults, 
                           boolean isVip, int amount, LoanApprovalService.Decision resultadoEsperado) {
        
        // Arrange
        var app = new LoanApprovalService.Applicant(income, score, hasDefaults, isVip);
        
        // Act
        LoanApprovalService.Decision resultadoReal = service.evaluateLoan(app, amount, 12);
        
        // Assert
        assertEquals(resultadoEsperado, resultadoReal);
    }

    // Le meto un stream con todos los casos/caminos al test
    static Stream<Arguments> proveerCasosDeNegocio() {
        return Stream.of(
            // Camino 1 
            Arguments.of("Rechazo Directo (Score 499)", 499, 1000, false, false, 1000, 
                         LoanApprovalService.Decision.REJECTED),
            // Camino 2
            Arguments.of("Rango Alto, Amount OK", 650, 2000, false, false, 10000, 
                    LoanApprovalService.Decision.APPROVED),
            // Camino 3
            Arguments.of("Rango Medio, Pobre", 500, 2000, false, false, 1000, 
                    LoanApprovalService.Decision.REJECTED),
            // Camino 4
            Arguments.of("Rango Medio, Moroso", 500, 3000, true, false, 1000, 
                    LoanApprovalService.Decision.REJECTED),
            // Camino 5
            Arguments.of("Bonus Fallo: No VIP", 600, 3000, false, false, 1000, 
                    LoanApprovalService.Decision.MANUAL_REVIEW),
            // Camino 6
            Arguments.of("Bonus Fallo: Score Bajo (599)", 599, 3000, false, true, 1000, 
                    LoanApprovalService.Decision.MANUAL_REVIEW),
            // Camino 7
            Arguments.of("Bonus Fallo: Con Defaults (Entrada Alta)", 700, 3000, true, true, 30000, 
                    LoanApprovalService.Decision.MANUAL_REVIEW),
            // Camino 8
            Arguments.of("Rango Alto, Amount Excesivo", 650, 2000, false, false, 20000, 
                    LoanApprovalService.Decision.MANUAL_REVIEW),
            // Camino 9
            Arguments.of("Bonus UPGRADE: Éxito", 600, 3000, false, true, 1000, 
                    LoanApprovalService.Decision.APPROVED)       
            
        );
    }
}