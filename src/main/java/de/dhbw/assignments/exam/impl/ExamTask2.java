package de.dhbw.assignments.exam.impl;

/**
 * Probeklausur Aufgabe 2 (7 Punkte) - Verzweigungen, Grenzwerte und Ausnahmen
 *
 * <ul>
 * <li>Die Struktur (Name, Parameter, Modifier) der gegebenen Methoden darf nicht veraendert werden.</li>
 * <li>Eigene (Hilfs-)Methoden duerfen erstellt und verwendet werden.</li>
 * <li>Die vorgegebenen Exam-Methoden werden zur finalen Pruefung verwendet.</li>
 * <li>Die main-Methode kann zum Test der Implementierung verwendet werden.</li>
 * </ul>
 */
public class ExamTask2
{

	/**
	 * <p>
	 * Diese Methode berechnet die Versandkosten eines Pakets in Cent.
	 * </p>
	 *
	 * <p><u>Anmerkung:</u><br>
	 * Die Kosten haengen vom Gewicht ab. Die Grenzen gehoeren jeweils noch zur <b>niedrigeren</b>
	 * Stufe ("bis 500 g" heisst: 500 g sind noch in der ersten Stufe).
	 * </p>
	 *
	 * <table border="1">
	 * <caption>Preisstufen</caption>
	 * <tr><th>Gewicht</th><th>Kosten</th></tr>
	 * <tr><td>bis 500 g</td><td>399 Cent</td></tr>
	 * <tr><td>bis 2000 g</td><td>549 Cent</td></tr>
	 * <tr><td>bis 5000 g</td><td>799 Cent</td></tr>
	 * <tr><td>bis 10000 g</td><td>1199 Cent</td></tr>
	 * <tr><td>bis 31500 g</td><td>1899 Cent</td></tr>
	 * </table>
	 *
	 * Folgende Bedingungen sind zu erfuellen:
	 * <ul>
	 * 	<li>Wenn das Gewicht kleiner oder gleich 0 ist, wird eine <code>IllegalArgumentException</code> geworfen</li>
	 * 	<li>Wenn das Gewicht groesser als 31500 g ist, wird eine <code>IllegalArgumentException</code> geworfen
	 * 	    (so schwere Pakete werden nicht verschickt)</li>
	 * 	<li>Bei Expressversand (<code>p_express == true</code>) kommen 600 Cent auf den Preis der Stufe dazu</li>
	 * </ul>
	 *
	 * <p><u>Beispiel:</u></p>
	 * <ul>
	 * <li>berechneVersandkosten( 500, false ) --&gt; 399</li>
	 * <li>berechneVersandkosten( 501, false ) --&gt; 549</li>
	 * <li>berechneVersandkosten( 5000, false ) --&gt; 799</li>
	 * <li>berechneVersandkosten( 2000, true ) --&gt; 1149</li>
	 * <li>berechneVersandkosten( 31501, false ) --&gt; IllegalArgumentException</li>
	 * <li>berechneVersandkosten( 0, false ) --&gt; IllegalArgumentException</li>
	 * </ul>
	 *
	 * <p><u>Hinweis:</u> Prüfen Sie zuerst die ungültigen Gewichte (zwei Bedingungen mit <code>||</code>). Danach die Stufen von unten nach oben mit <code>if / else if</code>: Weil jede Grenze noch zur niedrigeren Stufe gehört, schreiben Sie <code>&lt;=</code>. Merken Sie sich den Preis in einer Variablen und addieren Sie am Ende bei Expressversand die 600 Cent.</p>
	 *
	 * @param p_gewichtInGramm Das Gewicht des Pakets in Gramm
	 * @param p_express        <code>true</code> bei Expressversand
	 * @return int: die Versandkosten in Cent
	 * @throws IllegalArgumentException wenn das Gewicht kleiner/gleich 0 oder groesser als 31500 ist
	 */
	public static int berechneVersandkosten(final int p_gewichtInGramm, final boolean p_express)
	{
		return 0;
	}

	/**
	 * Zum testen. Dieser Code wird nicht bewertet.
	 * @param args Kommandozeilenargumente
	 */
	public static void main(String[] args)
	{
		// Hier koennen sie ihren eigenen Code zum Testen der Methode hinterlegen

		// System.out.println(berechneVersandkosten(500, false));    // sollte 399 sein
		// System.out.println(berechneVersandkosten(501, false));    // sollte 549 sein
		// System.out.println(berechneVersandkosten(2000, true));    // sollte 1149 sein
	}
}
