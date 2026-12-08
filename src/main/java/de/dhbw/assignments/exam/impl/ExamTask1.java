package de.dhbw.assignments.exam.impl;

import java.nio.charset.StandardCharsets;

/**
 * Probeklausur Aufgabe 1 (8 Punkte) - Strings und Schleifen
 *
 * <ul>
 * <li>Die Struktur (Name, Parameter, Modifier) der gegebenen Methoden darf nicht veraendert werden.</li>
 * <li>Eigene (Hilfs-)Methoden duerfen erstellt und verwendet werden.</li>
 * <li>Die vorgegebenen Exam-Methoden werden zur finalen Pruefung verwendet.</li>
 * <li>Die main-Methode kann zum Test der Implementierung verwendet werden.</li>
 * </ul>
 */
public class ExamTask1
{

	/**
	 * <p>
	 * Diese Methode komprimiert einen Text, indem aufeinanderfolgende gleiche Zeichen
	 * zusammengefasst werden.
	 * </p>
	 *
	 * <p><u>Anmerkung:</u><br>
	 * Eine Folge aus <code>n</code> gleichen Zeichen wird durch das Zeichen, gefolgt von der
	 * Zahl <code>n</code>, ersetzt. Besteht die Folge nur aus <b>einem</b> Zeichen, steht dort
	 * nur das Zeichen, ohne Zahl. Der Text enthaelt keine Ziffern.
	 * </p>
	 *
	 * Folgende Bedingungen sind zu erfuellen:
	 * <ul>
	 * 	<li>Wenn der uebergebene String den Wert <code>null</code> hat, soll <code>null</code> zurueckgegeben werden</li>
	 * 	<li>Wenn der uebergebene String die Laenge 0 hat, soll ein leerer String zurueckgegeben werden</li>
	 * 	<li>Gross- und Kleinschreibung zaehlt als Unterschied: 'A' und 'a' sind verschiedene Zeichen</li>
	 * 	<li>Die Anzahl kann mehrstellig sein (12 gleiche Zeichen ergeben z.B. "a12")</li>
	 * 	<li>Die Reihenfolge der Zeichen bleibt erhalten</li>
	 * </ul>
	 *
	 * <p><u>Beispiel:</u></p>
	 * <ul>
	 * <li>komprimiere( "aaabcc" ) --&gt; "a3bc2"</li>
	 * <li>komprimiere( "abc" ) --&gt; "abc"</li>
	 * <li>komprimiere( "aabbaa" ) --&gt; "a2b2a2"</li>
	 * <li>komprimiere( "AAaa" ) --&gt; "A2a2"</li>
	 * <li>komprimiere( "x" ) --&gt; "x"</li>
	 * <li>komprimiere( "" ) --&gt; ""</li>
	 * <li>komprimiere( null ) --&gt; null</li>
	 * </ul>
	 *
	 * <p><u>Hinweis:</u> Gehen Sie den Text Zeichen für Zeichen durch (<code>charAt</code>, <code>length</code>). Merken Sie sich das aktuelle Zeichen und zählen Sie, wie oft es hintereinander vorkommt. Kommt ein anderes Zeichen (oder ist der Text zu Ende), hängen Sie das Zeichen und - falls die Anzahl größer als 1 ist - die Anzahl an einen <code>StringBuilder</code> an (<code>append</code>, am Ende <code>toString()</code>). Vorsicht: Die <b>letzte</b> Folge darf nicht vergessen werden. Eine Zahl wird mit <code>append(zahl)</code> oder <code>String.valueOf(zahl)</code> zu Text.</p>
	 *
	 * @param p_text Der zu komprimierende Text
	 * @return String: der komprimierte Text, <code>null</code> wenn der Text <code>null</code> ist
	 */
	public static String komprimiere(final String p_text)
	{
		if(p_text == null) return null;
		if(p_text.equals("")) return "";

		StringBuilder ausgabe = new StringBuilder();
		char aktuell = p_text.charAt(0);
		int anzahl = 1;

		for(int i = 1; i < p_text.length(); i++){
			char c = p_text.charAt(i);
			if(c == aktuell) anzahl ++;
			else{
				ausgabe.append(aktuell);
				if(anzahl > 1) ausgabe.append(anzahl);
				aktuell = c;
				anzahl = 1;
			}
		}

		ausgabe.append(aktuell);
		if(anzahl > 1) ausgabe.append(anzahl);

		return ausgabe.toString();
	}

	/**
	 * Zum testen. Dieser Code wird nicht bewertet.
	 * @param args Kommandozeilenargumente
	 */
	public static void main(String[] args)
	{
		System.out.println(komprimiere("aaabbbccc"));
	}
}
