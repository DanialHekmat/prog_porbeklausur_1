package de.dhbw.assignments.exam.impl;

/**
 * Probeklausur Aufgabe 4 (10 Punkte) - Klasse, Konstruktor, Objekte mit Gedaechtnis
 *
 * <ul>
 * <li>Die Struktur (Name, Parameter, Modifier) der gegebenen Methoden darf nicht veraendert werden.</li>
 * <li>Eigene (Hilfs-)Methoden duerfen erstellt und verwendet werden.</li>
 * <li>Die vorgegebenen Methoden werden zur finalen Pruefung verwendet.</li>
 * <li>Die main-Methode kann zum Testen der eigenen Implementierung verwendet werden.</li>
 * </ul>
 *
 * <p>
 * <b>Diese Klasse stellt ein Paket dar.</b> Die Attribute und alle Methodenkoepfe sind vorgegeben:
 * Ersetzen Sie in jedem Rumpf die Zeile mit <code>throw new UnsupportedOperationException()</code> durch Ihren Code.
 * Fangen Sie mit dem Konstruktor und den Gettern an. Die Klasse
 * implementiert das vorgegebene Interface {@link Versandfaehig}.
 * </p>
 */
public class ExamTask4 implements Versandfaehig
{

	private String empfaenger;
	private int gewichtInGramm;

	/**
	 * <p>
	 * Erzeugt ein neues Paket und uebernimmt beide Werte in die Attribute.
	 * </p>
	 *
	 * @param p_empfaenger     Name des Empfaengers
	 * @param p_gewichtInGramm Gewicht des Pakets in Gramm (immer groesser als 0)
	 */
	public ExamTask4( final String p_empfaenger, final int p_gewichtInGramm )
	{
		empfaenger = p_empfaenger;
		gewichtInGramm = p_gewichtInGramm;
	}

	/**
	 * @return String: der Name des Empfaengers
	 */
	@Override
	public String empfaenger()
	{
		return this.empfaenger;
	}

	/**
	 * @return int: das aktuelle Gewicht in Gramm
	 */
	public int gewichtInGramm()
	{
		return this.gewichtInGramm;
	}

	/**
	 * <p>
	 * Liefert die Versandkosten in Cent: 300 Cent Grundgebuehr plus 250 Cent je
	 * <b>angefangenem</b> Kilogramm. Massgeblich ist das <b>aktuelle</b> Gewicht.
	 * </p>
	 *
	 * <p><u>Beispiel:</u></p>
	 * <ul>
	 * <li>new ExamTask4( "Meier", 1000 ).versandkostenInCent() --&gt; 550 (genau ein Kilogramm)</li>
	 * <li>new ExamTask4( "Meier", 1001 ).versandkostenInCent() --&gt; 800 (zwei angefangene Kilogramm)</li>
	 * <li>new ExamTask4( "Meier", 2500 ).versandkostenInCent() --&gt; 1050</li>
	 * </ul>
	 *
	 * <p><u>Hinweis:</u> Aufrunden ohne Kommazahlen: <code>(gewicht + 999) / 1000</code> ergibt die angefangenen Kilogramm (die Ganzzahldivision schneidet ab).</p>
	 *
	 * @return int: die Versandkosten in Cent
	 */
	@Override
	public int versandkostenInCent()
	{
		int grundGebuehr = 300;
		int kilogramm = (this.gewichtInGramm + 999) / 1000;

		return kilogramm * 250 + grundGebuehr;
	}

	/**
	 * <p>
	 * Legt zusaetzlichen Inhalt in das Paket: Das Gewicht erhoeht sich um <code>p_gramm</code>.
	 * </p>
	 *
	 * <ul>
	 * <li>Ist <code>p_gramm</code> kleiner oder gleich 0, passiert nichts</li>
	 * <li>Die Versandkosten richten sich anschliessend nach dem neuen Gewicht</li>
	 * </ul>
	 *
	 * <p><u>Beispiel:</u></p>
	 * <ul>
	 * <li>Ein Paket mit 1500 g (800 Cent) und <code>packeDazu( 600 )</code> hat danach 2100 g und 1050 Cent</li>
	 * </ul>
	 *
	 * <p><u>Hinweis:</u> Die Methode muss das Attribut des Objekts verändern (<code>gewichtInGramm += p_gramm</code>) - eine reine Berechnung ohne Zuweisung merkt sich nichts.</p>
	 *
	 * @param p_gramm Das Gewicht des zusaetzlichen Inhalts in Gramm
	 */
	public void packeDazu( final int p_gramm )
	{
		if(p_gramm > 0) {
			this.gewichtInGramm = this.gewichtInGramm + p_gramm;
		}
	}

	/**
	 * <p>
	 * Prueft, ob dieses Paket <b>schwerer</b> ist als das uebergebene.
	 * </p>
	 *
	 * <ul>
	 * <li>Bei gleichem Gewicht ist das Ergebnis <code>false</code></li>
	 * <li>Ist das uebergebene Paket <code>null</code>, ist das Ergebnis <code>false</code></li>
	 * </ul>
	 *
	 * <p><u>Hinweis:</u> Auf die Attribute eines anderen Objekts derselben Klasse dürfen Sie direkt zugreifen (<code>p_anderes.gewichtInGramm</code>). Vergessen Sie <code>null</code> nicht.</p>
	 *
	 * @param p_anderes Das Paket, mit dem verglichen wird
	 * @return boolean: true, wenn dieses Paket schwerer ist
	 */
	public boolean istSchwerer( final ExamTask4 p_anderes )
	{
		if(p_anderes == null) return false;
		return this.gewichtInGramm > p_anderes.gewichtInGramm;
	}

	/**
	 * <p>
	 * Liefert eine Beschreibung des Pakets, genau in diesem Format:
	 * </p>
	 *
	 * <pre>Meier: 2500 g, 1050 Cent</pre>
	 *
	 * <p><u>Wichtig:</u><br>
	 * Der Betrag ist ueber den Aufruf von <code>versandkostenInCent()</code> zu ermitteln
	 * und nicht direkt aus den Attributen zu berechnen. Aufgabe 5 baut darauf auf.
	 * </p>
	 *
	 * @return String: die Beschreibung des Pakets
	 */
	@Override
	public String toString()
	{
		return empfaenger + ": " + gewichtInGramm + " g, " + versandkostenInCent() + " Cent";
	}

	/**
	 * Zum testen. Dieser Code wird nicht bewertet.
	 * @param args Kommandozeilenargumente
	 */
	public static void main( String[] args )
	{
		// Hier koennen Sie eigenen Code zum Testen Ihrer Implementierung hinterlegen.

		//System.out.println( new ExamTask4( "Meier", 2500 ) );   // sollte "Meier: 2500 g, 1050 Cent" sein
	}
}
