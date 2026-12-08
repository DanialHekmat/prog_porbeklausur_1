package de.dhbw.assignments.exam.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.Timeout.ThreadMode;
import org.junit.jupiter.api.extension.ExtendWith;

import de.dhbw.assignments.exam.impl.testing.UniGraderTestResultExtension;

/**
 * Probeklausur Programmierung 1: 60 Tests, 60 Punkte (1 Test = 1 Punkt).
 *
 * <p>Der Code der Studierenden wird ausschliesslich per Reflection aufgerufen. So faellt bei einer
 * falschen Signatur nur die betroffene Aufgabe durch und nicht die ganze Testklasse.
 *
 * <p>Gegen die Musterloesung pruefen: {@code mvn test -Dexam.package=solution}
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@ExtendWith(UniGraderTestResultExtension.class)
class ExamUnitTest
{
	private static final int DEFAULT_TIMEOUT = 30;

	private static final String CLASS_TEMPLATE = "de.dhbw.assignments.exam." + System.getProperty("exam.package", "impl") + ".%s";
	// Alternativ von Hand umschalten:
	//private static final String CLASS_TEMPLATE = "de.dhbw.assignments.exam.solution.%s";


	//====================================================================================
	// ExamTask1
	//====================================================================================

	@Test
	@Order(1101)
	@DisplayName("ExamTask1.komprimiere: Angenommen die Methode wird mit null aufgerufen. Das erwartete Ergebnis der Methode ist null.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test1_Null() {
		assertNull(k(null), "Erwartet: null, wenn null uebergeben wird");
	}

	@Test
	@Order(1101)
	@DisplayName("ExamTask1.komprimiere: Angenommen die Methode wird mit einem leeren String aufgerufen. Das erwartete Ergebnis der Methode ist ein leerer String.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test1_EmptyString() {
		assertEquals("", k(""), "Erwartet: leerer String bei leerem Text");
	}

	@Test
	@Order(1101)
	@DisplayName("ExamTask1.komprimiere: Angenommen die Methode wird mit einem einzelnen Zeichen 'x' aufgerufen. Das erwartete Ergebnis der Methode ist \"x\".")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test1_SingleChar() {
		assertEquals("x", k("x"), "Erwartet: \"x\" - ein einzelnes Zeichen bekommt keine Zahl");
	}

	@Test
	@Order(1101)
	@DisplayName("ExamTask1.komprimiere: Angenommen die Methode wird mit 'abc' (keine Wiederholung) aufgerufen. Das erwartete Ergebnis der Methode ist \"abc\".")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test1_NoRepeats() {
		assertEquals("abc", k("abc"), "Erwartet: \"abc\", da kein Zeichen doppelt vorkommt");
	}

	@Test
	@Order(1101)
	@DisplayName("ExamTask1.komprimiere: Angenommen die Methode wird mit 'aaabcc' aufgerufen. Das erwartete Ergebnis der Methode ist \"a3bc2\".")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test1_Basic() {
		assertEquals("a3bc2", k("aaabcc"), "Erwartet: \"a3bc2\"");
	}

	@Test
	@Order(1101)
	@DisplayName("ExamTask1.komprimiere: Angenommen die Methode wird mit 'aabbaa' aufgerufen. Das erwartete Ergebnis der Methode ist \"a2b2a2\".")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test1_SameCharTwice() {
		assertEquals("a2b2a2", k("aabbaa"), "Erwartet: \"a2b2a2\" - das Zeichen a kommt in zwei getrennten Folgen vor");
	}

	@Test
	@Order(1101)
	@DisplayName("ExamTask1.komprimiere: Angenommen die Methode wird mit zwoelf 'a' aufgerufen. Das erwartete Ergebnis der Methode ist \"a12\".")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test1_MultiDigitCount() {
		assertEquals("a12", k("aaaaaaaaaaaa"), "Erwartet: \"a12\" - die Anzahl darf mehrstellig sein");
	}

	@Test
	@Order(1101)
	@DisplayName("ExamTask1.komprimiere: Angenommen die Methode wird mit 'AAaa' aufgerufen. Das erwartete Ergebnis der Methode ist \"A2a2\".")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test1_CaseSensitive() {
		assertEquals("A2a2", k("AAaa"), "Erwartet: \"A2a2\" - Gross- und Kleinschreibung sind verschiedene Zeichen");
	}


	//====================================================================================
	// ExamTask2
	//====================================================================================

	@Test
	@Order(1102)
	@DisplayName("ExamTask2.berechneVersandkosten: Angenommen die Methode wird mit 1 g und 500 g aufgerufen. Das erwartete Ergebnis der Methode ist 399 Cent (erste Stufe, 500 g gehoeren noch dazu).")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test2_FirstTier() {
		assertEquals(399, v(1, false), "Erwartet: 399 bei 1 g");
		assertEquals(399, v(500, false), "Erwartet: 399 bei 500 g - die Grenze gehoert zur niedrigeren Stufe");
	}

	@Test
	@Order(1102)
	@DisplayName("ExamTask2.berechneVersandkosten: Angenommen die Methode wird mit 501 g und 2000 g aufgerufen. Das erwartete Ergebnis der Methode ist 549 Cent (zweite Stufe).")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test2_SecondTier() {
		assertEquals(549, v(501, false), "Erwartet: 549 bei 501 g");
		assertEquals(549, v(2000, false), "Erwartet: 549 bei 2000 g - die Grenze gehoert zur niedrigeren Stufe");
	}

	@Test
	@Order(1102)
	@DisplayName("ExamTask2.berechneVersandkosten: Angenommen die Methode wird mit 2001 g und 5000 g aufgerufen. Das erwartete Ergebnis der Methode ist 799 Cent (dritte Stufe).")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test2_ThirdTier() {
		assertEquals(799, v(2001, false), "Erwartet: 799 bei 2001 g");
		assertEquals(799, v(5000, false), "Erwartet: 799 bei 5000 g - die Grenze gehoert zur niedrigeren Stufe");
	}

	@Test
	@Order(1102)
	@DisplayName("ExamTask2.berechneVersandkosten: Angenommen die Methode wird mit 5001 g, 10000 g, 10001 g und 31500 g aufgerufen. Das erwartete Ergebnis der Methode ist 1199 Cent bzw. 1899 Cent.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test2_UpperTiers() {
		assertEquals(1199, v(5001, false), "Erwartet: 1199 bei 5001 g");
		assertEquals(1199, v(10000, false), "Erwartet: 1199 bei 10000 g");
		assertEquals(1899, v(10001, false), "Erwartet: 1899 bei 10001 g");
		assertEquals(1899, v(31500, false), "Erwartet: 1899 bei 31500 g");
	}

	@Test
	@Order(1102)
	@DisplayName("ExamTask2.berechneVersandkosten: Angenommen die Methode wird mit 31501 g aufgerufen. Das erwartete Ergebnis der Methode ist eine IllegalArgumentException.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test2_TooHeavy() {
		assertThrows(IllegalArgumentException.class, () -> v(31501, false), "Erwartet: IllegalArgumentException bei mehr als 31500 g");
	}

	@Test
	@Order(1102)
	@DisplayName("ExamTask2.berechneVersandkosten: Angenommen die Methode wird mit 0 g und negativem Gewicht aufgerufen. Das erwartete Ergebnis der Methode ist eine IllegalArgumentException.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test2_NotPositive() {
		assertThrows(IllegalArgumentException.class, () -> v(0, false), "Erwartet: IllegalArgumentException bei 0 g");
		assertThrows(IllegalArgumentException.class, () -> v(-5, false), "Erwartet: IllegalArgumentException bei negativem Gewicht");
	}

	@Test
	@Order(1102)
	@DisplayName("ExamTask2.berechneVersandkosten: Angenommen die Methode wird mit Expressversand aufgerufen. Das erwartete Ergebnis der Methode ist der Preis der Stufe plus 600 Cent.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test2_Express() {
		assertEquals(999, v(500, true), "Erwartet: 399 + 600");
		assertEquals(1149, v(2000, true), "Erwartet: 549 + 600");
		assertEquals(2499, v(31500, true), "Erwartet: 1899 + 600");
		assertThrows(IllegalArgumentException.class, () -> v(31501, true), "Erwartet: IllegalArgumentException auch bei Express");
	}


	//====================================================================================
	// ExamTask3
	//====================================================================================

	@Test
	@Order(1103)
	@DisplayName("ExamTask3.istMagischesQuadrat: Angenommen die Methode wird mit null aufgerufen. Das erwartete Ergebnis der Methode ist false.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test3_Null() {
		assertFalse(m(null), "Erwartet: false, wenn null uebergeben wird");
	}

	@Test
	@Order(1103)
	@DisplayName("ExamTask3.istMagischesQuadrat: Angenommen die Methode wird mit einem leeren Array aufgerufen. Das erwartete Ergebnis der Methode ist false.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test3_EmptyArray() {
		assertFalse(m(new int[][] {}), "Erwartet: false bei leerem Array");
	}

	@Test
	@Order(1103)
	@DisplayName("ExamTask3.istMagischesQuadrat: Angenommen die Methode wird mit {{7}} aufgerufen. Das erwartete Ergebnis der Methode ist true.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test3_SingleCell() {
		assertTrue(m(new int[][] {{7}}), "Erwartet: true, da alle Summen 7 sind");
	}

	@Test
	@Order(1103)
	@DisplayName("ExamTask3.istMagischesQuadrat: Angenommen die Methode wird mit dem 3x3-Quadrat {{2,7,6},{9,5,1},{4,3,8}} aufgerufen. Das erwartete Ergebnis der Methode ist true.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test3_ThreeByThree() {
		assertTrue(m(new int[][] {{2, 7, 6}, {9, 5, 1}, {4, 3, 8}}), "Erwartet: true, alle Summen sind 15");
	}

	@Test
	@Order(1103)
	@DisplayName("ExamTask3.istMagischesQuadrat: Angenommen die Methode wird mit einem 4x4-Quadrat aufgerufen. Das erwartete Ergebnis der Methode ist true.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test3_FourByFour() {
		assertTrue(m(new int[][] {{16, 3, 2, 13}, {5, 10, 11, 8}, {9, 6, 7, 12}, {4, 15, 14, 1}}), "Erwartet: true, alle Summen sind 34");
	}

	@Test
	@Order(1103)
	@DisplayName("ExamTask3.istMagischesQuadrat: Angenommen die Methode wird mit lauter gleichen Zahlen {{5,5},{5,5}} aufgerufen. Das erwartete Ergebnis der Methode ist true.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test3_AllEqual() {
		assertTrue(m(new int[][] {{5, 5}, {5, 5}}), "Erwartet: true - die Zahlen muessen nicht verschieden sein");
	}

	@Test
	@Order(1103)
	@DisplayName("ExamTask3.istMagischesQuadrat: Angenommen die Methode wird mit {{1,2},{3,4}} aufgerufen. Das erwartete Ergebnis der Methode ist false.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test3_WrongSums() {
		assertFalse(m(new int[][] {{1, 2}, {3, 4}}), "Erwartet: false, die Summen sind verschieden");
		assertFalse(m(new int[][] {{1, 2, 3}, {2, 3, 1}, {4, 1, 1}}), "Erwartet: false, die Summen sind verschieden");
	}

	@Test
	@Order(1103)
	@DisplayName("ExamTask3.istMagischesQuadrat: Angenommen die Methode wird mit gleichen Zeilen- und Spaltensummen, aber falscher Diagonale aufgerufen. Das erwartete Ergebnis der Methode ist false.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test3_WrongDiagonal() {
		assertFalse(m(new int[][] {{1, 2, 3}, {3, 1, 2}, {2, 3, 1}}), "Erwartet: false, die Diagonale von links oben nach rechts unten hat die Summe 3");
		assertFalse(m(new int[][] {{1, 2, 3}, {2, 3, 1}, {3, 1, 2}}), "Erwartet: false, die Diagonale von rechts oben nach links unten hat die Summe 9");
	}

	@Test
	@Order(1103)
	@DisplayName("ExamTask3.istMagischesQuadrat: Angenommen die Methode wird mit einem nicht quadratischen Array aufgerufen. Das erwartete Ergebnis der Methode ist false.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test3_NotSquare() {
		assertFalse(m(new int[][] {{1, 2, 3}, {4, 5, 6}}), "Erwartet: false bei 2x3");
		assertFalse(m(new int[][] {{1, 2}, {3}}), "Erwartet: false bei unterschiedlich langen Zeilen");
	}

	@Test
	@Order(1103)
	@DisplayName("ExamTask3.istMagischesQuadrat: Angenommen die Methode wird mit einer null-Zeile aufgerufen. Das erwartete Ergebnis der Methode ist false.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test3_NullRow() {
		assertFalse(m(new int[][] {{1, 2}, null}), "Erwartet: false, wenn eine Zeile null ist");
	}


	//====================================================================================
	// ExamTask4
	//====================================================================================

	@Test
	@Order(1104)
	@DisplayName("ExamTask4: Ein Paket mit \"Meier\" und 2500 g merkt sich den Empfaenger.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test4_Empfaenger() {
		Object p = p4("Meier", 2500);
		assertEquals("Meier", call(p, "empfaenger"), "Erwartet: Der Konstruktor merkt sich den Empfaenger");
	}

	@Test
	@Order(1104)
	@DisplayName("ExamTask4: Ein Paket mit \"Meier\" und 2500 g merkt sich das Gewicht.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test4_Gewicht() {
		Object p = p4("Meier", 2500);
		assertEquals(2500, call(p, "gewichtInGramm"), "Erwartet: Der Konstruktor merkt sich das Gewicht");
	}

	@Test
	@Order(1104)
	@DisplayName("ExamTask4: Ein Paket mit genau 1000 g kostet 550 Cent.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test4_KostenGenauEinKilo() {
		assertEquals(550, kosten(p4("Meier", 1000)), "Erwartet: 300 + 250 * 1 Kilogramm");
	}

	@Test
	@Order(1104)
	@DisplayName("ExamTask4: Ein Paket mit 1001 g kostet 800 Cent (angefangene Kilogramm zaehlen voll).")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test4_KostenAngefangenesKilo() {
		assertEquals(800, kosten(p4("Meier", 1001)), "Erwartet: 300 + 250 * 2 - das angefangene Kilogramm zaehlt voll");
	}

	@Test
	@Order(1104)
	@DisplayName("ExamTask4: Pakete mit 1 g und 2500 g kosten 550 bzw. 1050 Cent.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test4_KostenWeitere() {
		assertEquals(550, kosten(p4("A", 1)), "Erwartet: 550 bei 1 g");
		assertEquals(1050, kosten(p4("A", 2500)), "Erwartet: 1050 bei 2500 g");
	}

	@Test
	@Order(1104)
	@DisplayName("ExamTask4: packeDazu(600) auf ein Paket mit 1500 g ergibt 2100 g und 1050 Cent.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test4_PackeDazu() {
		Object p = p4("Meier", 1500);
		assertEquals(800, kosten(p), "Erwartet: vorher 800 Cent");
		call(p, "packeDazu", int.class, 600);
		assertEquals(2100, call(p, "gewichtInGramm"), "Erwartet: 1500 + 600 = 2100 g - das Objekt muss sich das neue Gewicht merken");
		assertEquals(1050, kosten(p), "Erwartet: die Kosten richten sich nach dem neuen Gewicht");
	}

	@Test
	@Order(1104)
	@DisplayName("ExamTask4: packeDazu mit 0 oder negativem Gewicht aendert nichts.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test4_PackeDazuIgnoriert() {
		Object p = p4("Meier", 1500);
		call(p, "packeDazu", int.class, 0);
		call(p, "packeDazu", int.class, -300);
		assertEquals(1500, call(p, "gewichtInGramm"), "Erwartet: unveraendert, weil nur positive Gewichte dazukommen");
		call(p, "packeDazu", int.class, 1);
		assertEquals(1501, call(p, "gewichtInGramm"), "Erwartet: 1 g kommt dazu");
	}

	@Test
	@Order(1104)
	@DisplayName("ExamTask4: istSchwerer vergleicht das Gewicht zweier Pakete.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test4_IstSchwerer() {
		Object schwer = p4("A", 2000);
		Object leicht = p4("B", 500);
		Object gleich = p4("C", 2000);
		Class<?> paket = findClass(String.format(CLASS_TEMPLATE, "ExamTask4"));
		assertEquals(true, call(schwer, "istSchwerer", paket, leicht), "Erwartet: 2000 g sind schwerer als 500 g");
		assertEquals(false, call(leicht, "istSchwerer", paket, schwer), "Erwartet: 500 g sind nicht schwerer als 2000 g");
		assertEquals(false, call(schwer, "istSchwerer", paket, gleich), "Erwartet: bei gleichem Gewicht false");
		assertEquals(false, call(schwer, "istSchwerer", paket, null), "Erwartet: false, wenn null uebergeben wird");
	}

	@Test
	@Order(1104)
	@DisplayName("ExamTask4: toString liefert \"Meier: 2500 g, 1050 Cent\".")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test4_ToString() {
		assertEquals("Meier: 2500 g, 1050 Cent", p4("Meier", 2500).toString(), "Erwartet: Meier: 2500 g, 1050 Cent");
	}

	@Test
	@Order(1104)
	@DisplayName("ExamTask4: Zwei Pakete merken sich jeweils ihre eigenen Werte.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test4_ObjekteUnabhaengig() {
		Object a = p4("Meier", 100);
		Object b = p4("Schulz", 3000);
		call(b, "packeDazu", int.class, 500);
		assertEquals("Meier", call(a, "empfaenger"), "Erwartet: Das erste Paket behaelt seinen Empfaenger");
		assertEquals(100, call(a, "gewichtInGramm"), "Erwartet: Das erste Paket behaelt sein Gewicht, auch wenn das zweite aendert");
		assertEquals("Schulz", call(b, "empfaenger"), "Erwartet: Das zweite Paket hat seinen eigenen Empfaenger");
		assertEquals(3500, call(b, "gewichtInGramm"), "Erwartet: 3000 + 500");
	}


	//====================================================================================
	// ExamTask5
	//====================================================================================

	@Test
	@Order(1105)
	@DisplayName("ExamTask5: Konstruktor mit \"Meier\", 2500 g und 40 Prozent: alle drei Werte sind abfragbar.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test5_Konstruktor() {
		Object p = p5("Meier", 2500, 40);
		assertEquals("Meier", call(p, "empfaenger"), "Erwartet: Empfaenger aus der Oberklasse");
		assertEquals(2500, call(p, "gewichtInGramm"), "Erwartet: Gewicht aus der Oberklasse");
		assertEquals(40, call(p, "zuschlagProzent"), "Erwartet: Zuschlag 40");
	}

	@Test
	@Order(1105)
	@DisplayName("ExamTask5: 2500 g mit 40 Prozent kosten 1470 Cent.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test5_Kosten() {
		assertEquals(1470, kosten(p5("Meier", 2500, 40)), "Erwartet: 1050 + 1050 * 40 / 100 = 1470");
	}

	@Test
	@Order(1105)
	@DisplayName("ExamTask5: 1000 g mit 25 Prozent kosten 687 Cent (Zuschlag wird abgerundet).")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test5_KostenAbgerundet() {
		assertEquals(687, kosten(p5("Meier", 1000, 25)), "Erwartet: 550 + 137, denn 550 * 25 / 100 = 137,5 wird ganzzahlig abgeschnitten");
	}

	@Test
	@Order(1105)
	@DisplayName("ExamTask5: 1000 g mit 100 Prozent kosten das Doppelte.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test5_KostenVerdoppelt() {
		assertEquals(1100, kosten(p5("Meier", 1000, 100)), "Erwartet: 550 + 550 = 1100");
	}

	@Test
	@Order(1105)
	@DisplayName("ExamTask5: 1000 g mit 0 Prozent kosten wie ein normales Paket.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test5_KostenNullProzent() {
		assertEquals(550, kosten(p5("Meier", 1000, 0)), "Erwartet: 550 + 0");
	}

	@Test
	@Order(1105)
	@DisplayName("ExamTask5: Das geerbte packeDazu wirkt auf die Kosten des Expresspakets.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test5_PackeDazuWirkt() {
		Object p = p5("Meier", 1000, 100);
		call(p, "packeDazu", int.class, 1000);
		assertEquals(2000, call(p, "gewichtInGramm"), "Erwartet: packeDazu wird geerbt und aendert das Gewicht");
		assertEquals(1600, kosten(p), "Erwartet: 2000 g kosten normal 800, mit 100 Prozent Zuschlag 1600");
	}

	@Test
	@Order(1105)
	@DisplayName("ExamTask5: toString liefert \"Meier: 2500 g, 1470 Cent [Express +40%]\".")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test5_ToString() {
		assertEquals("Meier: 2500 g, 1470 Cent [Express +40%]", p5("Meier", 2500, 40).toString(), "Erwartet: Meier: 2500 g, 1470 Cent [Express +40%]");
	}

	@Test
	@Order(1105)
	@DisplayName("ExamTask5: toString zeigt nach packeDazu das neue Gewicht und die neuen Kosten.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test5_ToStringNachPackeDazu() {
		Object p = p5("Meier", 1000, 100);
		call(p, "packeDazu", int.class, 1500);
		assertEquals("Meier: 2500 g, 2100 Cent [Express +100%]", p.toString(), "Erwartet: 2500 g kosten normal 1050, mit 100 Prozent 2100");
	}

	@Test
	@Order(1105)
	@DisplayName("ExamTask5: Ueber die Oberklasse aufgerufen zaehlt das Objekt, nicht der Typ der Variablen.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test5_PolymorphieOberklasse() {
		Object p = p5("Meier", 1000, 100);
		Class<?> oberklasse = findClass(String.format(CLASS_TEMPLATE, "ExamTask4"));
		assertTrue(oberklasse.isInstance(p), "Erwartet: ExamTask5 ist ein ExamTask4 (extends)");
		assertEquals(1100, call(oberklasse, p, "versandkostenInCent"), "Erwartet: Der Aufruf ueber ExamTask4 liefert trotzdem die Kosten mit Zuschlag (dynamische Bindung)");
	}

	@Test
	@Order(1105)
	@DisplayName("ExamTask5: Ueber das Interface Versandfaehig aufgerufen zaehlt ebenfalls das Objekt.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test5_PolymorphieInterface() {
		Object p = p5("Meier", 1000, 100);
		Class<?> schnittstelle = findClass(String.format(CLASS_TEMPLATE, "Versandfaehig"));
		assertTrue(schnittstelle.isInstance(p), "Erwartet: ExamTask5 ist ein Versandfaehig");
		assertEquals(1100, call(schnittstelle, p, "versandkostenInCent"), "Erwartet: Der Aufruf ueber das Interface liefert die Kosten mit Zuschlag");
		assertEquals("Meier", call(schnittstelle, p, "empfaenger"), "Erwartet: der Empfaenger");
	}

	@Test
	@Order(1105)
	@DisplayName("ExamTask5: istSchwerer wird geerbt und funktioniert auch mit Expresspaketen.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test5_ErbtIstSchwerer() {
		Object express = p5("A", 3000, 10);
		Object normal = p4("B", 1000);
		Class<?> paket = findClass(String.format(CLASS_TEMPLATE, "ExamTask4"));
		assertEquals(true, call(express, "istSchwerer", paket, normal), "Erwartet: 3000 g sind schwerer als 1000 g");
		assertEquals(false, call(normal, "istSchwerer", paket, express), "Erwartet: 1000 g sind nicht schwerer als 3000 g");
	}


	//====================================================================================
	// ExamTask6
	//====================================================================================

	@Test
	@Order(1106)
	@DisplayName("ExamTask6: Ein Brief merkt sich Empfaenger und Einschreiben.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test6_BriefKonstruktor() {
		Object a = brief("Meier", false);
		Object b = brief("Schulz", true);
		assertEquals("Meier", call(a, "empfaenger"), "Erwartet: Empfaenger Meier");
		assertEquals(false, call(a, "istEinschreiben"), "Erwartet: kein Einschreiben");
		assertEquals("Schulz", call(b, "empfaenger"), "Erwartet: Empfaenger Schulz");
		assertEquals(true, call(b, "istEinschreiben"), "Erwartet: Einschreiben");
	}

	@Test
	@Order(1106)
	@DisplayName("ExamTask6: Ein Brief kostet 95 Cent, per Einschreiben 345 Cent.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test6_BriefKosten() {
		assertEquals(95, kosten(brief("Meier", false)), "Erwartet: 95 Cent");
		assertEquals(345, kosten(brief("Meier", true)), "Erwartet: 95 + 250 = 345 Cent");
	}

	@Test
	@Order(1106)
	@DisplayName("ExamTask6: toString liefert \"Brief an Meier: 95 Cent\" bzw. \"Brief an Meier (Einschreiben): 345 Cent\".")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test6_BriefToString() {
		assertEquals("Brief an Meier: 95 Cent", brief("Meier", false).toString(), "Erwartet: Brief an Meier: 95 Cent");
		assertEquals("Brief an Meier (Einschreiben): 345 Cent", brief("Meier", true).toString(), "Erwartet: Brief an Meier (Einschreiben): 345 Cent");
	}

	@Test
	@Order(1106)
	@DisplayName("ExamTask6: Ein Brief ist ein Versandfaehig und laesst sich darueber ansprechen.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test6_BriefIstVersandfaehig() {
		Object b = brief("Meier", true);
		Class<?> schnittstelle = findClass(String.format(CLASS_TEMPLATE, "Versandfaehig"));
		assertTrue(schnittstelle.isInstance(b), "Erwartet: ExamTask6 implementiert Versandfaehig");
		assertEquals(345, call(schnittstelle, b, "versandkostenInCent"), "Erwartet: Kosten ueber das Interface");
		assertEquals("Meier", call(schnittstelle, b, "empfaenger"), "Erwartet: Empfaenger ueber das Interface");
	}

	@Test
	@Order(1106)
	@DisplayName("ExamTask6: gesamtkosten mit null oder einem leeren Array liefert 0.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test6_GesamtkostenLeer() {
		assertEquals(0, gesamt(null), "Erwartet: 0 bei null");
		assertEquals(0, gesamt(sendungen()), "Erwartet: 0 bei leerem Array");
	}

	@Test
	@Order(1106)
	@DisplayName("ExamTask6: gesamtkosten addiert Pakete, Expresspakete und Briefe: 2115.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test6_GesamtkostenGemischt() {
		Object post = sendungen(p4("Meier", 1000), p5("Meier", 2500, 40), brief("Schulz", false));
		assertEquals(2115, gesamt(post), "Erwartet: 550 + 1470 + 95 - beim Expresspaket zaehlt der Preis MIT Zuschlag");
	}

	@Test
	@Order(1106)
	@DisplayName("ExamTask6: gesamtkosten ueberspringt null-Eintraege im Array.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test6_GesamtkostenNullEintraege() {
		Object post = sendungen(null, p4("Meier", 1000), null, brief("Schulz", true));
		assertEquals(895, gesamt(post), "Erwartet: 550 + 345, die null-Eintraege zaehlen nicht");
	}

	@Test
	@Order(1106)
	@DisplayName("ExamTask6: teuerste liefert die Sendung mit den hoechsten Kosten.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test6_TeuersteGemischt() {
		Object billig = p4("A", 1000);
		Object express = p5("B", 2500, 40);
		Object brief = brief("C", true);
		assertSame(express, teuerste(sendungen(billig, express, brief)), "Erwartet: das Expresspaket (1470 Cent) ist am teuersten");
	}

	@Test
	@Order(1106)
	@DisplayName("ExamTask6: Bei Gleichstand liefert teuerste die zuerst genannte Sendung.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test6_TeuersteGleichstand() {
		Object erstes = p4("A", 2500);
		Object zweites = p4("B", 2500);
		assertSame(erstes, teuerste(sendungen(erstes, zweites)), "Erwartet: bei Gleichstand die erste Sendung");
	}

	@Test
	@Order(1106)
	@DisplayName("ExamTask6: teuerste liefert bei null, leerem Array oder nur null-Eintraegen null.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test6_TeuersteLeer() {
		assertNull(teuerste(null), "Erwartet: null bei null");
		assertNull(teuerste(sendungen()), "Erwartet: null bei leerem Array");
		assertNull(teuerste(sendungen(null, null)), "Erwartet: null, wenn nur null-Eintraege vorhanden sind");
	}

	@Test
	@Order(1106)
	@DisplayName("ExamTask6: teuerste ueberspringt null-Eintraege im Array.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test6_TeuersteNullEintraege() {
		Object brief = brief("A", false);
		assertSame(brief, teuerste(sendungen(null, brief, null)), "Erwartet: das einzige vorhandene Element, auch wenn null davor steht");
	}

	@Test
	@Order(1106)
	@DisplayName("ExamTask6: kostenFuer summiert alle Sendungen eines Empfaengers: 2020.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test6_KostenFuerSumme() {
		Object post = sendungen(p4("Meier", 1000), brief("Schulz", false), p5("Meier", 2500, 40));
		assertEquals(2020, kostenFuer(post, "Meier"), "Erwartet: 550 + 1470");
		assertEquals(95, kostenFuer(post, "Schulz"), "Erwartet: 95");
	}

	@Test
	@Order(1106)
	@DisplayName("ExamTask6: kostenFuer liefert 0 ohne Treffer, bei null und bei anderer Schreibweise.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test6_KostenFuerKeinTreffer() {
		Object post = sendungen(p4("Meier", 1000));
		assertEquals(0, kostenFuer(post, "Nobody"), "Erwartet: 0 ohne Treffer");
		assertEquals(0, kostenFuer(post, "meier"), "Erwartet: 0, Gross-/Kleinschreibung zaehlt");
		assertEquals(0, kostenFuer(null, "Meier"), "Erwartet: 0 bei null");
	}

	@Test
	@Order(1106)
	@DisplayName("ExamTask6: kostenFuer ueberspringt null-Eintraege im Array.")
	@Timeout(value = DEFAULT_TIMEOUT, unit = TimeUnit.SECONDS, threadMode = ThreadMode.SEPARATE_THREAD)
	void test6_KostenFuerNullEintraege() {
		Object post = sendungen(null, p4("Meier", 1000), null);
		assertEquals(550, kostenFuer(post, "Meier"), "Erwartet: 550, die null-Eintraege stoeren nicht");
	}


	//====================================================================================
	// Aufrufe der Aufgaben (ueber Reflection)
	//====================================================================================

	private static final Class<?>[] KEINE = {};

	private static String k(String text) {
		Class<?> examClass = findClass(String.format(CLASS_TEMPLATE, "ExamTask1"));
		Method method = findMethod(examClass, true, "komprimiere", String.class);
		return invokeStaticMethod(method, String.class, (Object) text);
	}

	private static int v(int gewicht, boolean express) {
		Class<?> examClass = findClass(String.format(CLASS_TEMPLATE, "ExamTask2"));
		Method method = findMethod(examClass, true, "berechneVersandkosten", int.class, boolean.class);
		return invokeStaticMethod(method, Integer.class, gewicht, express);
	}

	private static boolean m(int[][] quadrat) {
		Class<?> examClass = findClass(String.format(CLASS_TEMPLATE, "ExamTask3"));
		Method method = findMethod(examClass, true, "istMagischesQuadrat", int[][].class);
		return invokeStaticMethod(method, Boolean.class, (Object) quadrat);
	}

	private static Object p4(String empfaenger, int gewicht) {
		return newObject("ExamTask4", new Class<?>[] {String.class, int.class}, empfaenger, gewicht);
	}

	private static Object p5(String empfaenger, int gewicht, int zuschlag) {
		return newObject("ExamTask5", new Class<?>[] {String.class, int.class, int.class}, empfaenger, gewicht, zuschlag);
	}

	private static int kosten(Object sendung) {
		return (Integer) call(sendung, "versandkostenInCent");
	}

	private static Object brief(String empfaenger, boolean einschreiben) {
		return newObject("ExamTask6", new Class<?>[] {String.class, boolean.class}, empfaenger, einschreiben);
	}

	/** Baut ein Array vom Typ Versandfaehig[] (das Interface wird ueber Reflection geladen). */
	private static Object sendungen(Object... elemente) {
		final Class<?> schnittstelle = findClass(String.format(CLASS_TEMPLATE, "Versandfaehig"));
		final Object feld = Array.newInstance(schnittstelle, elemente.length);

		for (int i = 0; i < elemente.length; i++) {
			Array.set(feld, i, elemente[i]);
		}

		return feld;
	}

	private static Class<?> feldTyp() {
		return Array.newInstance(findClass(String.format(CLASS_TEMPLATE, "Versandfaehig")), 0).getClass();
	}

	private static int gesamt(Object feld) {
		final Class<?> examClass = findClass(String.format(CLASS_TEMPLATE, "ExamTask6"));
		final Method method = findMethod(examClass, true, "gesamtkosten", feldTyp());
		return invokeStaticMethod(method, Integer.class, feld);
	}

	private static Object teuerste(Object feld) {
		final Class<?> examClass = findClass(String.format(CLASS_TEMPLATE, "ExamTask6"));
		final Method method = findMethod(examClass, true, "teuerste", feldTyp());
		return invokeStaticMethod(method, Object.class, feld);
	}

	private static int kostenFuer(Object feld, String empfaenger) {
		final Class<?> examClass = findClass(String.format(CLASS_TEMPLATE, "ExamTask6"));
		final Method method = findMethod(examClass, true, "kostenFuer", feldTyp(), String.class);
		return invokeStaticMethod(method, Integer.class, feld, empfaenger);
	}

	/** Ruft eine Methode ohne Parameter auf. */
	private static Object call(Object target, String name) {
		return invoke(target.getClass(), target, name, KEINE);
	}

	/** Ruft eine Methode ohne Parameter auf, die in der angegebenen Klasse gesucht wird (Oberklasse). */
	private static Object call(Class<?> klasse, Object target, String name) {
		return invoke(klasse, target, name, KEINE);
	}

	/** Ruft eine Methode mit einem Parameter auf. */
	private static Object call(Object target, String name, Class<?> parameterTyp, Object argument) {
		return invoke(target.getClass(), target, name, new Class<?>[] {parameterTyp}, argument);
	}


	//====================================================================================
	// Reflection utility methods
	//====================================================================================

	private static Object newObject(String className, Class<?>[] types, Object... args) {
		final Class<?> examClass = findClass(String.format(CLASS_TEMPLATE, className));

		try {
			final Constructor<?> constructor = examClass.getConstructor(types);
			return constructor.newInstance(args);
		} catch (NoSuchMethodException ex) {
			throw new Error("Der Konstruktor von " + className + " fehlt oder hat andere Parameter: " + Arrays.toString(types), ex);
		} catch (Throwable th) {
			handleThrowable(th);
		}

		return null;
	}

	private static Object invoke(Class<?> klasse, Object target, String name, Class<?>[] types, Object... args) {
		final Method method = findMethod(klasse, false, name, types);

		try {
			return method.invoke(target, args);
		} catch (Throwable th) {
			handleThrowable(th);
		}

		return null;
	}

	private static void handleThrowable(Throwable p_th) {
		Throwable th = p_th;

		if (th instanceof Error) {
			throw (Error) th;
		}

		while (th.getCause() != null) {
			th = th.getCause();
		}

		if (th instanceof Error) {
			throw (Error) th;
		}

		// RuntimeExceptions (z.B. IllegalArgumentException) weiterwerfen,
		// damit assertThrows() sie abfangen kann
		if (th instanceof RuntimeException) {
			throw (RuntimeException) th;
		}

		// Checked Exceptions (z.B. IOException) in RuntimeException wrappen
		throw new RuntimeException(th);
	}

	private static final Class<?> findClass(final String p_className) {
		try {
			return Class.forName(p_className);
		} catch (ClassNotFoundException ex) {
			throw new Error(ex);
		} catch (Throwable th) {
			handleThrowable(th);
		}

		return null;
	}

	private static final <T> Method findMethod(Class<T> p_class, boolean p_isStatic, String p_methodeName, Class<?>... p_parameterList) {
		try {
			Method l_method = p_class.getMethod(p_methodeName, p_parameterList);

			if (p_isStatic && !Modifier.isStatic(l_method.getModifiers())) {
				throw new NoSuchMethodException(l_method + " should be static!");
			}

			return l_method;
		} catch (NoSuchMethodException ex) {
			throw new Error(ex);
		} catch (Throwable th) {
			handleThrowable(th);
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	private static <T> T invokeStaticMethod(Method p_method, Class<T> p_returnType, Object... args) {
		try {
			return (T) p_method.invoke(null, args);
		} catch (java.lang.ClassCastException ex) {
			throw new Error(ex);
		} catch (Throwable th) {
			handleThrowable(th);
		}

		return null;
	}
}
