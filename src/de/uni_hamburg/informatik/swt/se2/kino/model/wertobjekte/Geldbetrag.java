package de.uni_hamburg.informatik.swt.se2.kino.model.wertobjekte;

/**
 * Ein Geldbetrag, dargestellt in ganzen Eurocent. Der Geldbetrag ist ein
 * unveränderliches Wertobjekt. Er ermöglicht das Rechnen mit Geldbeträgen
 * sowie eine String-Repräsentation der Form "EE,CC" (E = Euro, C = Cent),
 * wobei beliebig viele Stellen für den Euro-Anteil möglich sind.
 * 
 * Negative Geldbeträge sind nicht zulässig.
 * 
 * @author Julius
 * @version SoSe 2026
 */
public final class Geldbetrag implements Comparable<Geldbetrag>
{
    private final int _eurocent;

    /** 
     * Initialisiert einen Geldbetrag.
     * 
     * @param eurocent der Betrag in Eurocent.
     * 
     * @require eurocent >= 0
     * 
     * @ensure getEurocent() == eurocent
     */
    private Geldbetrag(int eurocent)
    {
        assert eurocent >= 0 : "Vorbedingung verletzt: eurocent >= 0";

        _eurocent = eurocent;
    }

    /**
     * Erstellt einen Geldbetrag aus einer Anzahl von Eurocent.
     * 
     * @param eurocent der Betrag in Eurocent.
     * 
     * @return der Geldbetrag, der dem übergebenen Eurocent-Wert entspricht.
     * 
     * @require eurocent >= 0
     * 
     * @ensure result != null
     * @ensure result.getEurocent() == eurocent
     */
    public static Geldbetrag fromInt(int eurocent)
    {
        assert eurocent >= 0 : "Vorbedingung verletzt: eurocent >= 0";

        return new Geldbetrag(eurocent);
    }

    /**
     * Erstellt einen Geldbetrag aus einer String-Repräsentation der Form
     * "EE,CC" (E = Euro, C = Cent), z. B. "12,50".
     * 
     * @param text die String-Repräsentation des Betrags.
     * 
     * @return der Geldbetrag, der dem übergebenen Text entspricht.
     * 
     * @require text != null
     * 
     * @ensure result != null
     * 
     * @throws IllegalArgumentException wenn der Text nicht dem erwarteten
     *             Format entspricht.
     */
    public static Geldbetrag fromString(String text)
    {
        assert text != null : "Vorbedingung verletzt: text != null";

        if (!text.matches("\\d+,\\d\\d"))
        {
            throw new IllegalArgumentException(
                    "Betrag muss im Format EE,CC angegeben werden.");
        }

        String[] teile = text.split(",");
        int euro = Integer.parseInt(teile[0]);
        int cent = Integer.parseInt(teile[1]);

        if (euro > (Integer.MAX_VALUE - cent) / 100)
        {
            throw new IllegalArgumentException("Betrag ist zu groß.");
        }

        return fromInt(euro * 100 + cent);
    }

    /**
     * Gibt den Betrag in Eurocent zurück.
     * 
     * @return den Betrag in Eurocent.
     */
    public int getEurocent()
    {
        return _eurocent;
    }

    /**
     * Prüft, ob dieser Geldbetrag mit dem gegebenen Betrag addiert werden
     * kann, ohne dass ein Überlauf entsteht.
     * 
     * @param betrag der zu addierende Geldbetrag.
     * 
     * @return true, wenn die Addition ohne Überlauf möglich ist, sonst false.
     * 
     * @require betrag != null
     */
    public boolean kannAddieren(Geldbetrag betrag)
    {
        assert betrag != null : "Vorbedingung verletzt: betrag != null";

        return _eurocent <= Integer.MAX_VALUE - betrag._eurocent;
    }

    /**
     * Prüft, ob der gegebene Betrag von diesem Geldbetrag subtrahiert werden
     * kann, ohne dass ein negativer Geldbetrag entsteht.
     * 
     * @param betrag der zu subtrahierende Geldbetrag.
     * 
     * @return true, wenn die Subtraktion möglich ist, sonst false.
     * 
     * @require betrag != null
     */
    public boolean kannSubtrahieren(Geldbetrag betrag)
    {
        assert betrag != null : "Vorbedingung verletzt: betrag != null";

        return _eurocent >= betrag._eurocent;
    }

    /**
     * Prüft, ob dieser Geldbetrag mit dem gegebenen Faktor multipliziert
     * werden kann, ohne dass ein Überlauf entsteht.
     * 
     * @param faktor der Faktor.
     * 
     * @return true, wenn die Multiplikation ohne Überlauf möglich ist, sonst
     *         false.
     * 
     * @require faktor >= 0
     */
    public boolean kannMultiplizieren(int faktor)
    {
        assert faktor >= 0 : "Vorbedingung verletzt: faktor >= 0";

        return faktor == 0 || _eurocent <= Integer.MAX_VALUE / faktor;
    }

    /**
     * Prüft, ob dieser Geldbetrag 0,00 Euro entspricht.
     * 
     * @return true, wenn der Betrag null ist, sonst false.
     */
    public boolean istNull()
    {
        return _eurocent == 0;
    }

    /**
     * Addiert den gegebenen Geldbetrag zu diesem Geldbetrag.
     * 
     * @param summand der zu addierende Geldbetrag.
     * 
     * @return die Summe der beiden Geldbeträge.
     * 
     * @require summand != null
     * @require kannAddieren(summand)
     * 
     * @ensure result != null
     */
    public Geldbetrag addieren(Geldbetrag summand)
    {
        assert summand != null : "Vorbedingung verletzt: summand != null";
        assert kannAddieren(summand) : "Vorbedingung verletzt: kannAddieren(summand)";

        return fromInt(_eurocent + summand._eurocent);
    }

    /**
     * Subtrahiert den gegebenen Geldbetrag von diesem Geldbetrag.
     * 
     * @param subtrahend der zu subtrahierende Geldbetrag.
     * 
     * @return die Differenz der beiden Geldbeträge.
     * 
     * @require subtrahend != null
     * @require kannSubtrahieren(subtrahend)
     * 
     * @ensure result != null
     */
    public Geldbetrag subtrahieren(Geldbetrag subtrahend)
    {
        assert subtrahend != null : "Vorbedingung verletzt: subtrahend != null";
        assert kannSubtrahieren(subtrahend) : "Vorbedingung verletzt: kannSubtrahieren(subtrahend)";

        return fromInt(_eurocent - subtrahend._eurocent);
    }

    /**
     * Multipliziert diesen Geldbetrag mit dem gegebenen Faktor.
     * 
     * @param faktor der Faktor.
     * 
     * @return das Produkt aus Geldbetrag und Faktor.
     * 
     * @require faktor >= 0
     * @require kannMultiplizieren(faktor)
     * 
     * @ensure result != null
     */
    public Geldbetrag multiplizieren(int faktor)
    {
        assert faktor >= 0 : "Vorbedingung verletzt: faktor >= 0";
        assert kannMultiplizieren(faktor) : "Vorbedingung verletzt: kannMultiplizieren(faktor)";

        return fromInt(_eurocent * faktor);
    }

    /**
     * Gibt den formatierten String dieses Geldbetrags in der Form "EE,CC"
     * zurück.
     * 
     * @ensure result != null
     */
    public String getFormatiertenString()
    {
        int euro = _eurocent / 100;
        return euro + "," + getFormatiertenCentAnteil();
    }

    /**
     * Gibt den zweistelligen, formatierten Cent-Anteil dieses Geldbetrags
     * zurück.
     * 
     * @ensure result != null
     */
    public String getFormatiertenCentAnteil()
    {
        int cent = _eurocent % 100;
        if (cent < 10)
        {
            return "0" + cent;
        }
        return String.valueOf(cent);
    }

    @Override
    public String toString()
    {
        return getFormatiertenString();
    }

    @Override
    public boolean equals(Object o)
    {
        return (o instanceof Geldbetrag) && equals((Geldbetrag) o);
    }

    private boolean equals(Geldbetrag andererBetrag)
    {
        return _eurocent == andererBetrag._eurocent;
    }

    @Override
    public int hashCode()
    {
        return _eurocent;
    }

    @Override
    public int compareTo(Geldbetrag betrag)
    {
        assert betrag != null : "Vorbedingung verletzt: betrag != null";

        return Integer.compare(_eurocent, betrag._eurocent);
    }
}

