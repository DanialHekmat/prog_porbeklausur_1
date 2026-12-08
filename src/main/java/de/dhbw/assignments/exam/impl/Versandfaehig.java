package de.dhbw.assignments.exam.impl;

/**
 * Probeklausur - vorgegebenes Interface (<b>nicht verändern</b>).
 *
 * <p>
 * Alles, was verschickt werden kann, hat einen Empfänger und Versandkosten. Das Interface wird
 * in den Aufgaben 4, 5 und 6 verwendet.
 * </p>
 */
public interface Versandfaehig
{

	/**
	 * @return String: der Name des Empfängers
	 */
	String empfaenger();

	/**
	 * @return int: die Versandkosten in Cent
	 */
	int versandkostenInCent();
}
