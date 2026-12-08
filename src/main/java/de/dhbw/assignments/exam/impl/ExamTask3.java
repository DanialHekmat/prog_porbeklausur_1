package de.dhbw.assignments.exam.impl;

/**
 * Probeklausur Aufgabe 3 (10 Punkte) - Zweidimensionale Arrays
 *
 * <ul>
 * <li>Die Struktur (Name, Parameter, Modifier) der gegebenen Methoden darf nicht veraendert werden.</li>
 * <li>Eigene (Hilfs-)Methoden duerfen erstellt und verwendet werden.</li>
 * <li>Die vorgegebenen Exam-Methoden werden zur finalen Pruefung verwendet.</li>
 * <li>Die main-Methode kann zum Test der Implementierung verwendet werden.</li>
 * </ul>
 */
public class ExamTask3
{

	/**
	 * <p>
	 * Diese Methode prueft, ob ein zweidimensionales Array ein magisches Quadrat darstellt.
	 * </p>
	 *
	 * <p><u>Anmerkung:</u><br>
	 * Ein magisches Quadrat ist quadratisch (gleich viele Zeilen wie Spalten) und hat in
	 * <b>allen</b> Zeilen, <b>allen</b> Spalten und in <b>beiden</b> Diagonalen dieselbe Summe.
	 * Die Zahlen muessen <b>nicht</b> verschieden sein.
	 * </p>
	 *
	 * Folgende Bedingungen sind zu erfuellen:
	 * <ul>
	 * 	<li>Wenn das uebergebene Array den Wert <code>null</code> hat, soll <code>false</code> zurueckgegeben werden</li>
	 * 	<li>Wenn das uebergebene Array die Laenge 0 hat, soll <code>false</code> zurueckgegeben werden</li>
	 * 	<li>Wenn eine Zeile <code>null</code> ist, soll <code>false</code> zurueckgegeben werden</li>
	 * 	<li>Wenn das Array nicht quadratisch ist (auch bei unterschiedlich langen Zeilen), soll <code>false</code> zurueckgegeben werden</li>
	 * 	<li>Ein Array mit nur einer Zahl ({@code {{7}}}) ist ein magisches Quadrat</li>
	 * 	<li>Die Diagonalen sind die von links oben nach rechts unten und die von rechts oben nach links unten</li>
	 * </ul>
	 *
	 * <p><u>Beispiel:</u></p>
	 * <ul>
	 * <li>istMagischesQuadrat( {{2,7,6},{9,5,1},{4,3,8}} ) --&gt; true (alle Summen sind 15)</li>
	 * <li>istMagischesQuadrat( {{5,5},{5,5}} ) --&gt; true (alle Summen sind 10)</li>
	 * <li>istMagischesQuadrat( {{7}} ) --&gt; true</li>
	 * <li>istMagischesQuadrat( {{1,2},{3,4}} ) --&gt; false</li>
	 * <li>istMagischesQuadrat( {{1,2,3},{4,5,6}} ) --&gt; false (nicht quadratisch)</li>
	 * <li>istMagischesQuadrat( null ) --&gt; false</li>
	 * </ul>
	 *
	 * <p><u>Hinweis:</u> Prüfen Sie zuerst <code>null</code>, leer und die Zeilen, <b>bevor</b> Sie rechnen. Merken Sie sich die Summe der ersten Zeile als Sollwert und vergleichen Sie alle anderen Summen damit. Bei <code>n</code> Zeilen gilt: Die Zeile <code>i</code> hat die Summe aller <code>q[i][j]</code>, die Spalte <code>i</code> die Summe aller <code>q[j][i]</code>, die Diagonale von links oben nach rechts unten besteht aus <code>q[i][i]</code>, die andere aus <code>q[i][n - 1 - i]</code>.</p>
	 *
	 * @param p_quadrat Das zu pruefende Array
	 * @return boolean: true, wenn es ein magisches Quadrat ist, andernfalls false
	 */
	public static boolean istMagischesQuadrat(final int[][] p_quadrat)
	{
		if(p_quadrat == null || p_quadrat.length == 0) return false;

		int n = p_quadrat.length;

		for(int i = 0; i < n; i++){
			if (p_quadrat[i] == null || p_quadrat[i].length != n) return false;
		}

		int sollwert = 0;
		for(int j = 0; j < n; j++){
			sollwert += p_quadrat[0][j];
		}

		int zeilenSumme = 0;
		for(int i = 0; i < n; i++){
			for(int j = 0; j < n; j++){
				zeilenSumme += p_quadrat[i][j];
			}

			if(zeilenSumme != sollwert) return false;
			zeilenSumme = 0;
		}

		int spaltenSumme = 0;
		for(int i = 0; i < n; i++){
			for(int j = 0; j < n; j++){
				spaltenSumme += p_quadrat[j][i];
			}

			if(spaltenSumme != sollwert) return false;
			spaltenSumme = 0;
		}

		int summeDiagVonLinks = 0;
		for(int i = 0; i < n; i++){
			summeDiagVonLinks += p_quadrat[i][i];

		}
		if(summeDiagVonLinks != sollwert) return false;

		int summeDiagVonRechts = 0;
		for(int i = 0; i < n; i++){
			summeDiagVonRechts += p_quadrat[i][n - 1 - i];

		}
		if(summeDiagVonRechts != sollwert) return false;

		return true;
	}

	/**
	 * Zum testen. Dieser Code wird nicht bewertet.
	 * @param args Kommandozeilenargumente
	 */
	public static void main(String[] args)
	{


		//System.out.println(istMagischesQuadrat(new int[][] {{2,7,6},{9,5,1},{4,3,8}}));   // sollte true sein
		// System.out.println(istMagischesQuadrat(new int[][] {{1,2},{3,4}}));               // sollte false sein
	}
}
