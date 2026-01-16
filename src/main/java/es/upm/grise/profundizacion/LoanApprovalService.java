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

		// Node 11
		int score = applicant.creditScore();
		boolean hasDefaults = applicant.hasRecentDefaults();
		int income = applicant.monthlyIncome();

		Decision decision;

		if (score < 500) {
			// Node 12
			decision = Decision.REJECTED;
			// Node 13
		} else if (score < 650) {
			// Node 14
			if (income >= 2500 && !hasDefaults) {
				// Node 15
				decision = Decision.MANUAL_REVIEW;
			} else {
				// Node 16
				decision = Decision.REJECTED;
			}
		} else {
			// Node 17
			if (amountRequested <= income * 8) {
				// Node 18
				decision = Decision.APPROVED;
			} else {
				// Node 19
				decision = Decision.MANUAL_REVIEW;
			}
		}

		// Node 20
		if (decision == Decision.MANUAL_REVIEW && applicant.isVip() && score >= 600 && !hasDefaults) {
			// Node 21
			decision = Decision.APPROVED;
		}

		// Node 22
		return decision;
	}

	private void validate(Applicant applicant, int amountRequested, int termMonths) {
		// Node 2
		Objects.requireNonNull(applicant, "applicant cannot be null");
		// Node 3
		if (amountRequested <= 0) {
			// Node 4
			throw new IllegalArgumentException("amountRequested must be > 0");
		}
		// Node 5
		if (termMonths < 6 || termMonths > 84) {
			// Node 6
			throw new IllegalArgumentException("termMonths must be between 6 and 84");
		}
		// Node 7
		if (applicant.monthlyIncome() <= 0) {
			// Node 8
			throw new IllegalArgumentException("monthlyIncome must be > 0");
		}
		// Node 9
		if (applicant.creditScore() < 0 || applicant.creditScore() > 850) {
			// Node 10
			throw new IllegalArgumentException("creditScore must be between 0 and 850");
		}
	}

	public enum Decision {
		APPROVED, MANUAL_REVIEW, REJECTED
	}

	public record Applicant(int monthlyIncome, int creditScore, boolean hasRecentDefaults, boolean isVip) {
	}
}

