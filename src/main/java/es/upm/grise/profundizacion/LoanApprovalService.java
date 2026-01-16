package es.upm.grise.profundizacion;

import java.util.Objects;

public class LoanApprovalService {

	/**
	 * Método X: contiene decisiones encadenadas y compuestas para análisis estructural.
	 * <p>
	 * Regla (simplificada):
	 * - Entradas inválidas -> excepción
	 * - Score < 500 -> REJECTED
	 * - 500..649 -> si income alto y no tiene impagos -> MANUAL_REVIEW; si no -> REJECTED
	 * - >= 650 -> si amount <= income*8 -> APPROVED; si no -> MANUAL_REVIEW
	 * - Además, si el cliente es VIP y score>=600 y no tiene impagos -> se eleva a APPROVED si estaba en MANUAL_REVIEW
	 */
	public Decision evaluateLoan(Applicant applicant, int amountRequested, int termMonths) {
		//Node 1
		validate(applicant, amountRequested, termMonths);

		// Node 10
		int score = applicant.creditScore();
		boolean hasDefaults = applicant.hasRecentDefaults();
		int income = applicant.monthlyIncome();

		Decision decision;

		if (score < 500) {
			decision = Decision.REJECTED;
			// Node 11
		} else if (score < 650) {
			// Node 12
			if (income >= 2500 && !hasDefaults) {
				// Node 13
				decision = Decision.MANUAL_REVIEW;
			} else {
				// Node 14
				decision = Decision.REJECTED;
			}
		} else {
			// Node 15
			if (amountRequested <= income * 8) {
				// Node 16
				decision = Decision.APPROVED;
			} else {
				// Node 17
				decision = Decision.MANUAL_REVIEW;
			}
		}

		// Node 18
		if (decision == Decision.MANUAL_REVIEW && applicant.isVip() && score >= 600 && !hasDefaults) {
			// Node 19
			decision = Decision.APPROVED;
		}

		// Node 20
		return decision;
	}

	private void validate(Applicant applicant, int amountRequested, int termMonths) {
		Objects.requireNonNull(applicant, "applicant cannot be null");
		// Node 2
		if (amountRequested <= 0) {
			// Node 3
			throw new IllegalArgumentException("amountRequested must be > 0");
		}
		// Node 4
		if (termMonths < 6 || termMonths > 84) {
			// Node 5
			throw new IllegalArgumentException("termMonths must be between 6 and 84");
		}
		// Node 6
		if (applicant.monthlyIncome() <= 0) {
			// Node 7
			throw new IllegalArgumentException("monthlyIncome must be > 0");
		}
		// Node 8
		if (applicant.creditScore() < 0 || applicant.creditScore() > 850) {
			// Node 9
			throw new IllegalArgumentException("creditScore must be between 0 and 850");
		}
	}

	public enum Decision {
		APPROVED, MANUAL_REVIEW, REJECTED
	}

	public record Applicant(int monthlyIncome, int creditScore, boolean hasRecentDefaults, boolean isVip) {
	}
}

