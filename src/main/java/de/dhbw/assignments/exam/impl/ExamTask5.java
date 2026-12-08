package de.dhbw.assignments.exam.impl;

/**
 * Probeklausur Aufgabe 5 (11 Punkte) - Vererbung und Ueberschreiben
 *
 * <ul>
 * <li>Die Struktur (Name, Parameter, Modifier) der gegebenen Methoden darf nicht veraendert werden.</li>
 * <li>Eigene (Hilfs-)Methoden duerfen erstellt und verwendet werden.</li>
 * <li>Die vorgegebenen Methoden werden zur finalen Pruefung verwendet.</li>
 * <li>Die main-Methode kann zum Testen der eigenen Implementierung verwendet werden.</li>
 * </ul>
 *
 * <p>
 * <b>Diese Klasse erbt von ExamTask4 und stellt ein Expresspaket dar.</b>
 * Auf die Versandkosten wird ein prozentualer Zuschlag aufgeschlagen. Alles andere
 * (Empfaenger, Gewicht, <code>packeDazu</code>, <code>istSchwerer</code>) wird geerbt und
 * darf hier <b>nicht</b> noch einmal geschrieben werden.
 * </p>
 */
public class ExamTask5 extends ExamTask4
{

	private int zuschlagProzent;

	/**
	 * <p>
	 * Erzeugt ein neues Expresspaket. Empfaenger und Gewicht werden an die Oberklasse
	 * weitergereicht, der Zuschlag wird hier gemerkt.
	 * </p>
	 *
	 * @param p_empfaenger      Name des Empfaengers
	 * @param p_gewichtInGramm  Gewicht des Pakets in Gramm
	 * @param p_zuschlagProzent Zuschlag in Prozent der normalen Versandkosten (zwischen 0 und 100)
	 */
	public ExamTask5( final String p_empfaenger, final int p_gewichtInGramm, final int p_zuschlagProzent )
	{
		super( p_empfaenger, p_gewichtInGramm );
		this.zuschlagProzent = p_zuschlagProzent;

	}

	/**
	 * @return int: der Zuschlag in Prozent
	 */
	public int zuschlagProzent()
	{
		return zuschlagProzent;
	}

	/**
	 * <p>
	 * Liefert die Versandkosten einschliesslich Zuschlag, in Cent.
	 * </p>
	 *
	 * <ul>
	 * <li>Die normalen Versandkosten sind ueber die Oberklasse zu ermitteln.</li>
	 * <li>Der Zuschlag betraegt <code>normaleKosten * zuschlagProzent / 100</code>,
	 *     ganzzahlig gerechnet (Nachkommastellen entfallen).</li>
	 * </ul>
	 *
	 * <p><u>Beispiel:</u></p>
	 * <ul>
	 * <li>new ExamTask5( "Meier", 2500, 40 ).versandkostenInCent() --&gt; 1470 (1050 + 420)</li>
	 * <li>new ExamTask5( "Meier", 1000, 25 ).versandkostenInCent() --&gt; 687 (550 + 137, denn 137,5 wird abgeschnitten)</li>
	 * </ul>
	 *
	 * <p><u>Hinweis:</u> Holen Sie die normalen Kosten mit <code>super.versandkostenInCent()</code> und rechnen Sie ganzzahlig: <code>normal * zuschlagProzent / 100</code> (erst multiplizieren, dann teilen). Für <code>toString</code> hilft <code>super.toString()</code>. Empfänger, Gewicht, <code>packeDazu</code> und <code>istSchwerer</code> werden geerbt und müssen nicht noch einmal geschrieben werden.</p>
	 *
	 * @return int: die Versandkosten inklusive Zuschlag, in Cent
	 */
	@Override
	public int versandkostenInCent()
	{
		int normalKosten = super.versandkostenInCent();
		return normalKosten + (normalKosten * zuschlagProzent / 100);
	}

	/**
	 * <p>
	 * Liefert die Beschreibung der Oberklasse, ergaenzt um den Hinweis auf den Zuschlag,
	 * genau in diesem Format:
	 * </p>
	 *
	 * <pre>Meier: 2500 g, 1470 Cent [Express +40%]</pre>
	 *
	 * <p><u>Anmerkung:</u><br>
	 * Der vordere Teil stammt aus der Oberklasse und zeigt bereits die Kosten
	 * einschliesslich Zuschlag. Grund: Die Oberklasse ermittelt die Kosten ueber die Methode, die hier
	 * ueberschrieben wird (dynamische Bindung). Sie muessen dafuer nichts weiter tun.
	 * </p>
	 *
	 * @return String: die Beschreibung des Expresspakets
	 */
	@Override
	public String toString()
	{
		return super.toString() + " [Express +" + zuschlagProzent + "%]";
	}

	/**
	 * Zum testen. Dieser Code wird nicht bewertet.
	 * @param args Kommandozeilenargumente
	 */
	public static void main( String[] args )
	{
		// Hier koennen Sie eigenen Code zum Testen Ihrer Implementierung hinterlegen.

		System.out.println( new ExamTask5( "Meier", 2500, 40 ) );   // sollte "Meier: 2500 g, 1470 Cent [Express +40%]" sein
	}
}
