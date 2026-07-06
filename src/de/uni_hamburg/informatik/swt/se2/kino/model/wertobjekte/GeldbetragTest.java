package de.uni_hamburg.informatik.swt.se2.kino.model.wertobjekte;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

/**
 * Testklasse für die Wertobjekt-Klasse Geldbetrag.
 * 
 * @author SE2-Team
 * @version SoSe 2026
 */
public class GeldbetragTest
{
    private Geldbetrag _einEuroFuenfzig;
    private Geldbetrag _zweiEuro;
    private Geldbetrag _nullbetrag;

    @Before
    public void setUp()
    {
        _einEuroFuenfzig = Geldbetrag.fromInt(150);
        _zweiEuro = Geldbetrag.fromInt(200);
        _nullbetrag = Geldbetrag.fromInt(0);
    }

    @Test
    public void testFromInt()
    {
        Geldbetrag betrag = Geldbetrag.fromInt(1250);

        assertEquals("12,50", betrag.getFormatiertenString());
        assertEquals(1250, betrag.getEurocent());
    }

    @Test
    public void testFromString()
    {
        Geldbetrag betrag = Geldbetrag.fromString("12,50");

        assertEquals(Geldbetrag.fromInt(1250), betrag);
    }

    @Test
    public void testFromStringMitMehrAlsZweiEuroStellen()
    {
        Geldbetrag betrag = Geldbetrag.fromString("1234,05");

        assertEquals(Geldbetrag.fromInt(123405), betrag);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testFromStringMitUngueltigemText()
    {
        Geldbetrag.fromString("abc");
    }

    @Test(expected = IllegalArgumentException.class)
    public void testFromStringMitFalschemFormat()
    {
        Geldbetrag.fromString("12,5");
    }

    @Test
    public void testIstNull()
    {
        assertTrue(_nullbetrag.istNull());
        assertFalse(_einEuroFuenfzig.istNull());
    }

    @Test
    public void testKannAddieren()
    {
        assertTrue(_einEuroFuenfzig.kannAddieren(_zweiEuro));
    }

    @Test
    public void testKannAddierenMitUeberlauf()
    {
        Geldbetrag maxBetrag = Geldbetrag.fromInt(Integer.MAX_VALUE);

        assertFalse(maxBetrag.kannAddieren(Geldbetrag.fromInt(1)));
    }

    @Test
    public void testAddieren()
    {
        Geldbetrag ergebnis = _einEuroFuenfzig.addieren(_zweiEuro);

        assertEquals(Geldbetrag.fromInt(350), ergebnis);
    }

    @Test
    public void testKannSubtrahieren()
    {
        assertTrue(_zweiEuro.kannSubtrahieren(_einEuroFuenfzig));
        assertFalse(_einEuroFuenfzig.kannSubtrahieren(_zweiEuro));
    }

    @Test
    public void testSubtrahieren()
    {
        Geldbetrag ergebnis = _zweiEuro.subtrahieren(_einEuroFuenfzig);

        assertEquals(Geldbetrag.fromInt(50), ergebnis);
    }

    @Test
    public void testKannMultiplizieren()
    {
        assertTrue(_einEuroFuenfzig.kannMultiplizieren(3));
    }

    @Test
    public void testKannMultiplizierenMitUeberlauf()
    {
        Geldbetrag maxBetrag = Geldbetrag.fromInt(Integer.MAX_VALUE);

        assertFalse(maxBetrag.kannMultiplizieren(2));
    }

    @Test
    public void testMultiplizieren()
    {
        Geldbetrag ergebnis = _einEuroFuenfzig.multiplizieren(3);

        assertEquals(Geldbetrag.fromInt(450), ergebnis);
    }

    @Test
    public void testGetFormatiertenString()
    {
        Geldbetrag betrag = Geldbetrag.fromInt(1205);

        assertEquals("12,05", betrag.getFormatiertenString());
    }

    @Test
    public void testGetFormatiertenCentAnteil()
    {
        Geldbetrag betrag = Geldbetrag.fromInt(1205);

        assertEquals("05", betrag.getFormatiertenCentAnteil());
    }

    @Test
    public void testToString()
    {
        assertEquals("2,00", _zweiEuro.toString());
    }

    @Test
    public void testEqualsUndHashCode()
    {
        Geldbetrag betrag1 = Geldbetrag.fromInt(150);
        Geldbetrag betrag2 = Geldbetrag.fromInt(150);

        assertEquals(betrag1, betrag2);
        assertEquals(betrag1.hashCode(), betrag2.hashCode());
    }

    @Test
    public void testCompareToKleiner()
    {
        assertTrue(_einEuroFuenfzig.compareTo(_zweiEuro) < 0);
    }

    @Test
    public void testCompareToGleich()
    {
        assertEquals(0, _einEuroFuenfzig.compareTo(Geldbetrag.fromInt(150)));
    }

    @Test
    public void testCompareToGroesser()
    {
        assertTrue(_zweiEuro.compareTo(_einEuroFuenfzig) > 0);
    }
}
