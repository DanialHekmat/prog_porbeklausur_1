package de.dhbw.assignments.exam.impl;

/**
 * Probeklausur Aufgabe 6 (14 Punkte) - Interface und Polymorphie
 *
 * <ul>
 * <li>Die Struktur (Name, Parameter, Modifier) der gegebenen Methoden darf nicht veraendert werden.</li>
 * <li>Eigene (Hilfs-)Methoden duerfen erstellt und verwendet werden.</li>
 * <li>Die vorgegebenen Methoden werden zur finalen Pruefung verwendet.</li>
 * <li>Die main-Methode kann zum Testen der eigenen Implementierung verwendet werden.</li>
 * </ul>
 *
 * <p>
 * <b>Diese Klasse stellt einen Brief dar</b> und implementiert das vorgegebene Interface
 * {@link Versandfaehig} - genau wie <code>ExamTask4</code>. Ein Brief ist <b>kein</b> Paket: Er hat
 * kein Gewicht und erbt nichts von <code>ExamTask4</code>. Zusaetzlich enthaelt die Klasse drei
 * statische Methoden, die mit <b>beliebigen</b> versandfaehigen Dingen arbeiten (Pakete,
 * Expresspakete, Briefe durcheinander).
 * </p>
 */
public class ExamTask6 implements Versandfaehig
{

	private String empfaenger;
	private boolean einschreiben;

	/**
	 * <p>
	 * Erzeugt einen neuen Brief.
	 * </p>
	 *
	 * @param p_empfaenger   Name des Empfaengers
	 * @param p_einschreiben <code>true</code>, wenn der Brief per Einschreiben verschickt wird
	 */
	public ExamTask6( final String p_empfaenger, final boolean p_einschreiben )
	{
		empfaenger = p_empfaenger;
		einschreiben = p_einschreiben;
	}

	/**
	 * @return String: der Name des Empfaengers
	 */
	@Override
	public String empfaenger()
	{
		return empfaenger;
	}

	/**
	 * @return boolean: true, wenn der Brief per Einschreiben verschickt wird
	 */
	public boolean istEinschreiben()
	{
		if(einschreiben) return true;
		return false;
	}

	/**
	 * <p>
	 * Liefert die Versandkosten in Cent: ein Brief kostet 95 Cent, per Einschreiben kommen
	 * 250 Cent dazu.
	 * </p>
	 *
	 * <p><u>Beispiel:</u></p>
	 * <ul>
	 * <li>new ExamTask6( "Meier", false ).versandkostenInCent() --&gt; 95</li>
	 * <li>new ExamTask6( "Meier", true ).versandkostenInCent() --&gt; 345</li>
	 * </ul>
	 *
	 * @return int: die Versandkosten in Cent
	 */
	@Override
	public int versandkostenInCent()
	{
		if(this.einschreiben) return 345;
		return 95;
	}

	/**
	 * <p>
	 * Liefert eine Beschreibung des Briefs, genau in einem dieser Formate:
	 * </p>
	 *
	 * <pre>Brief an Meier: 95 Cent
	 * Brief an Meier (Einschreiben): 345 Cent</pre>
	 *
	 * @return String: die Beschreibung des Briefs
	 */
	@Override
	public String toString()
	{
		if(einschreiben) return "Brief an " + empfaenger + " (Einschreiben): " + versandkostenInCent() + " Cent";
		return "Brief an " + empfaenger + ": " + versandkostenInCent() + " Cent";
	}

	/**
	 * <p>
	 * Liefert die Summe der Versandkosten aller Sendungen, in Cent.
	 * </p>
	 *
	 * Folgende Bedingungen sind zu erfuellen:
	 * <ul>
	 * 	<li>Ist das Array <code>null</code> oder leer, ist das Ergebnis 0</li>
	 * 	<li>Eintraege, die <code>null</code> sind, werden uebersprungen</li>
	 * 	<li>Es darf keine Unterscheidung der Sendungsarten im Code stehen (kein <code>instanceof</code>) -
	 * 	    einfach <code>versandkostenInCent()</code> aufrufen</li>
	 * </ul>
	 *
	 * <p><u>Beispiel:</u></p>
	 * <ul>
	 * <li>{ Paket 1000 g (550), Expresspaket 2500 g +40 % (1470), Brief ohne Einschreiben (95) } --&gt; 2115</li>
	 * </ul>
	 *
	 * <p><u>Hinweis:</u> Ein Eintrag im Array kann <code>null</code> sein: Prüfen Sie vor jedem Aufruf mit <code>if (sendung != null)</code>. Sie müssen nicht wissen, ob eine Sendung ein Paket, ein Expresspaket oder ein Brief ist - rufen Sie einfach <code>versandkostenInCent()</code> am Interface auf.</p>
	 *
	 * @param p_sendungen Die Sendungen
	 * @return int: die Gesamtkosten in Cent
	 */
	public static int gesamtkosten( final Versandfaehig[] p_sendungen )
	{
		if(p_sendungen == null || p_sendungen.length == 0) return 0;

		int gesamtkosten = 0;
		for(int i = 0; i < p_sendungen.length; i++){
			if(p_sendungen[i] != null) gesamtkosten += p_sendungen[i].versandkostenInCent();
		}
		return gesamtkosten;
	}

	/**
	 * <p>
	 * Liefert die Sendung mit den hoechsten Versandkosten.
	 * </p>
	 *
	 * Folgende Bedingungen sind zu erfuellen:
	 * <ul>
	 * 	<li>Ist das Array <code>null</code>, leer oder enthaelt es nur <code>null</code>-Eintraege, ist das Ergebnis <code>null</code></li>
	 * 	<li>Haben mehrere Sendungen dieselben hoechsten Kosten, wird die <b>erste</b> geliefert</li>
	 * 	<li>Eintraege, die <code>null</code> sind, werden uebersprungen</li>
	 * </ul>
	 *
	 * <p><u>Hinweis:</u> Merken Sie sich die bisher teuerste Sendung (am Anfang <code>null</code>). Ersetzen Sie sie, wenn noch keine gemerkt ist <b>oder</b> eine Sendung <b>teurer</b> ist (<code>&gt;</code>, nicht <code>&gt;=</code>) - dann gewinnt bei Gleichstand die erste. Vergessen Sie <code>null</code>-Einträge nicht.</p>
	 *
	 * @param p_sendungen Die Sendungen
	 * @return Versandfaehig: die teuerste Sendung
	 */
	public static Versandfaehig teuerste( final Versandfaehig[] p_sendungen )
	{
		Versandfaehig teuerste = null;
		if(p_sendungen == null) return null;
		for(int i = 0; i < p_sendungen.length; i++){
			Versandfaehig v = p_sendungen[i];
			if( teuerste != null || v.versandkostenInCent() > teuerste.versandkostenInCent());
			teuerste = v;
		}
		return teuerste;
	}

	/**
	 * <p>
	 * Liefert die Summe der Versandkosten aller Sendungen an einen bestimmten Empfaenger, in Cent.
	 * </p>
	 *
	 * Folgende Bedingungen sind zu erfuellen:
	 * <ul>
	 * 	<li>Ist das Array <code>null</code> oder enthaelt keine Sendung an den Empfaenger, ist das Ergebnis 0</li>
	 * 	<li>Eintraege, die <code>null</code> sind, werden uebersprungen</li>
	 * 	<li>Der Name wird mit <code>equals</code> verglichen (Gross-/Kleinschreibung zaehlt)</li>
	 * </ul>
	 *
	 * <p><u>Beispiel:</u></p>
	 * <ul>
	 * <li>{ Paket an "Meier" (550), Brief an "Schulz" (95), Expresspaket an "Meier" (1470) } und
	 *     <code>kostenFuer( ..., "Meier" )</code> --&gt; 2020</li>
	 * </ul>
	 *
	 * <p><u>Hinweis:</u> Vergleichen Sie den Namen mit <code>equals</code> (nicht mit <code>==</code>) und rufen Sie <code>empfaenger()</code> am Interface auf. Vergessen Sie <code>null</code>-Einträge nicht.</p>
	 *
	 * @param p_sendungen  Die Sendungen
	 * @param p_empfaenger Der gesuchte Empfaenger
	 * @return int: die Summe der Kosten fuer diesen Empfaenger in Cent
	 */
	public static int kostenFuer( final Versandfaehig[] p_sendungen, final String p_empfaenger )
	{
		//TODO: Diesen Kommentar und die nachfolgende Code-Zeile bitte loeschen
		throw new UnsupportedOperationException();
	}

	/**
	 * Zum testen. Dieser Code wird nicht bewertet.
	 * @param args Kommandozeilenargumente
	 */
	public static void main( String[] args )
	{
		// Hier koennen Sie eigenen Code zum Testen Ihrer Implementierung hinterlegen.

		// Versandfaehig[] post = { new ExamTask4( "Meier", 1000 ), new ExamTask6( "Schulz", false ) };
		// System.out.println( gesamtkosten( post ) );   // sollte 645 sein
	}
}
