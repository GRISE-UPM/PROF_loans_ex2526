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
    public Decision evaluateLoan(                                                               /* 17 */
            Applicant applicant,
            int amountRequested,
            int termMonths
    ) {
        validate(applicant, amountRequested, termMonths);                                       

        int score = applicant.creditScore();
        boolean hasDefaults = applicant.hasRecentDefaults();
        int income = applicant.monthlyIncome();

        Decision decision;

        if (score < 500) {                                                                      /* 30 */
            decision = Decision.REJECTED;                                                       /* 31 */
        } else if (score < 650) {                                                               /* 32 */
            if (income >= 2500 && !hasDefaults) {                                               /* 33a(income >= 2500), 33b(!hasDefaults) */
                decision = Decision.MANUAL_REVIEW;                                              /* 34 */
            } else {                                                                            
                decision = Decision.REJECTED;                                                   /* 36 */
            }
        } else {                        
            if (amountRequested <= income * 8) {                                                /* 39 */
                decision = Decision.APPROVED;                                                   /* 40 */
            } else {
                decision = Decision.MANUAL_REVIEW;                                              /* 42 */
            }
        }

        if (decision == Decision.MANUAL_REVIEW                                                  /* 46a */
                && applicant.isVip()                                                            /* 46b */
                && score >= 600                                                                 /* 46c */
                && !hasDefaults) {                                                              /* 46d */
            decision = Decision.APPROVED;                                                       /* 50 */
        }

        return decision;                                                                        /* 53 */
    }

    private void validate(Applicant applicant, int amountRequested, int termMonths) {           /* 56 */
        Objects.requireNonNull(applicant, "applicant cannot be null");                          /* 57 */
        if (amountRequested <= 0) {                                                             /* 58 */
            throw new IllegalArgumentException("amountRequested must be > 0");                  /* 59 */
        }
        if (termMonths < 6 || termMonths > 84) {                                                /* 61a(termMonths < 6), 61b(termMonths > 84) */
            throw new IllegalArgumentException("termMonths must be between 6 and 84");          /* 62 */
        }
        if (applicant.monthlyIncome() <= 0) {                                                   /* 64 */
            throw new IllegalArgumentException("monthlyIncome must be > 0");                    /* 65 */
        }
        if (applicant.creditScore() < 0 || applicant.creditScore() > 850) {                     /* 67a(creditScore < 0), 67b(creditScore > 850) */
            throw new IllegalArgumentException("creditScore must be between 0 and 850");        /* 68 */
        }
    }

    public enum Decision {
        APPROVED, MANUAL_REVIEW, REJECTED
    }

    public record Applicant(int monthlyIncome, int creditScore, boolean hasRecentDefaults, boolean isVip) { }
}

