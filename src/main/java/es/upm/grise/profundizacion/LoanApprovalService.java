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
        // Nodo 1: Validar parámetros 
        validate(applicant, amountRequested, termMonths);

        // Nodo 2: obtener variables
        int score = applicant.creditScore();
        boolean hasDefaults = applicant.hasRecentDefaults();
        int income = applicant.monthlyIncome();

        Decision decision;

        // Nodo 3: La puntuación crediticia (score) es < 500
        if (score < 500) {
            // Nodo 4: La decisión del préstamo es rechazado por nodo 3
            decision = Decision.REJECTED;
        
        // Nodo 5: La puntuación crediticia (score) es > 500 y < 650
        } else if (score < 650) {
            // Nodo 6: ingreso mensual >=2500 y no tiene impagos
            if (income >= 2500 && !hasDefaults) {
                // Nodo 7: La decision del prestamo es revisar manualmente por nodo 6
                decision = Decision.MANUAL_REVIEW;
            // Nodo 8: ingreso mensual < 2500 o tiene impago o ambas 
            } else {
                // Nodo 9: La decision del prestamo es rechazada por nodo 8
                decision = Decision.REJECTED;
            }
        // Nodo 10: La puntuación crediticia (score) es >= 650
        } else {
            // Nodo 11: La cantidad solicitada es < al ingreso * 8
            if (amountRequested <= income * 8) {
                // Nodo 12: La decision del prestamo es aprobada
                decision = Decision.APPROVED;
            // Nodo 13: La cantidad solicitada es > al ingreso * 8
            } else {
                // Nodo 14: La decision del prestamo es revisar manualmente por nodo 13
                decision = Decision.MANUAL_REVIEW;
            }
        }

        // Nodo 15: es vip + score >= 600 + no tiene impagos
        if (decision == Decision.MANUAL_REVIEW
                && applicant.isVip()
                && score >= 600
                && !hasDefaults) {
            // Nodo 16: La decision del prestamo es aprobada 
            decision = Decision.APPROVED;
        }

        return decision;
    }

    private void validate(Applicant applicant, int amountRequested, int termMonths) {
        Objects.requireNonNull(applicant, "applicant cannot be null");
        if (amountRequested <= 0) {
            throw new IllegalArgumentException("amountRequested must be > 0");
        }
        if (termMonths < 6 || termMonths > 84) {
            throw new IllegalArgumentException("termMonths must be between 6 and 84");
        }
        if (applicant.monthlyIncome() <= 0) {
            throw new IllegalArgumentException("monthlyIncome must be > 0");
        }
        if (applicant.creditScore() < 0 || applicant.creditScore() > 850) {
            throw new IllegalArgumentException("creditScore must be between 0 and 850");
        }
    }

    public enum Decision {
        APPROVED, MANUAL_REVIEW, REJECTED
    }

    public record Applicant(int monthlyIncome, int creditScore, boolean hasRecentDefaults, boolean isVip) { }
}

