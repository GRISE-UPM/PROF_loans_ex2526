package es.upm.grise.profundizacion;

import java.util.Objects;

public class LoanApprovalService {

    /**
     * Método X: contiene decisiones encadenadas y compuestas para análisis estructural.
     *
     * Regla (simplificada):
     * - Entradas inválidas -> excepción
     * - Score < 500 -> REJECTED
     * - 500..649 -> si income alto y no tiene impagos -> MANUAL_REVIEW; si no -> REJECTED
     * - >= 650 -> si amount <= income*8 -> APPROVED; si no -> MANUAL_REVIEW
     * - Además, si el cliente es VIP y score>=600 y no tiene impagos -> se eleva a APPROVED si estaba en MANUAL_REVIEW
     */
    public Decision evaluateLoan(
            Applicant applicant,
            int amountRequested,
            int termMonths
    ) {
    	// BASE = 1 NODO1
        validate(applicant, amountRequested, termMonths);

        int score = applicant.creditScore();
        boolean hasDefaults = applicant.hasRecentDefaults();
        int income = applicant.monthlyIncome();

        Decision decision;

        if (score < 500) { // +1 NODO2
            decision = Decision.REJECTED; // NODO3
        } else if (score < 650) { // +1 NODO4
            if (income >= 2500 && !hasDefaults) { // +2 NODO5
                decision = Decision.MANUAL_REVIEW; // NODO6
            } else {
                decision = Decision.REJECTED; // NODO7
            }
        } else {
            if (amountRequested <= income * 8) { // +1 NODO8
                decision = Decision.APPROVED; // NODO9
            } else {
                decision = Decision.MANUAL_REVIEW; // NODO10
            }
        }

        if (decision == Decision.MANUAL_REVIEW // +1 NODO11
                && applicant.isVip() // +1
                && score >= 600 // +1
                && !hasDefaults) { // +1 
            decision = Decision.APPROVED; // NODO12
        } 

        return decision; // NODO13
        // TOTAL = 10 clases de equivalencia.
    }

    private void validate(Applicant applicant, int amountRequested, int termMonths) {
    	// BASE = 1
        Objects.requireNonNull(applicant, "applicant cannot be null"); // +1
        if (amountRequested <= 0) { // +1
            throw new IllegalArgumentException("amountRequested must be > 0");
        }
        if (termMonths < 6 || termMonths > 84) { // +2
            throw new IllegalArgumentException("termMonths must be between 6 and 84");
        }
        if (applicant.monthlyIncome() <= 0) { // +1
            throw new IllegalArgumentException("monthlyIncome must be > 0");
        }
        if (applicant.creditScore() < 0 || applicant.creditScore() > 850) { // +2
            throw new IllegalArgumentException("creditScore must be between 0 and 850");
        }
        //TOTAL = 8 clases de equivalencia.
    }

    public enum Decision {
        APPROVED, MANUAL_REVIEW, REJECTED
    }

    public record Applicant(int monthlyIncome, int creditScore, boolean hasRecentDefaults, boolean isVip) { }
}

//Hacen falta 17 tests para probarlo todo (el happy ending de validate se integra en los tests de evaluateLoan).
