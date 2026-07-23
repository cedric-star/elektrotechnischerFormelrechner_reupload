import java.util.ArrayList;

public class Einheiten {
    float[] FaktorenF;
    String[] FaktorenS;

    float[] PermeabilitatFaktorenF;
    String[] PermeabilitatFaktorenS;


    String[][] Spannung;
    String[][] Stromstrarke;
    String[][] Zeit;
    String[][] Ladungsmenge;
    String[][] Leistung;
    String[][] Wiederstand;
    String[][] Amplitude;
    String[][] Frequenz;
    String[][] SpezWiderstand;
    String[][] LeiterLange;
    String[][] Querschnittsflache;
    String[][] Temperaturkoeffizient;
    String[][] Temperatur;
    String[][] KapazitatPlattenkondensator;
    String[][] Dielektrizitatszahl;
    String[][] Flussdichte;
    String[][] Permeabilitat;
    String[][] Verschiebungsstrome;
    String[][] Kraft;
    String[][] Winkel;
    String[][] Indutkivitat;
    String[][] Anzahl;
    String[][] IndDurchOhm;
    //jede Einheit wird als Arrays gespeichert

    public Einheiten() {
        //Aufbau: {basisinfos}, {faktorumrechnung}, {ausgabe: milli, usw.}
        //Faktoren:
        FaktorenF = new float[]{1, 1000000, 1000, 100, 10, 0.1f, 0.01f, 0.001f, 0.000001f, 0.000000001f};
        FaktorenS = new String[]{"", "Mega", "Kilo", "Hekto", "Deka", "Dezi", "Zenti", "Milli", "Mikro", "Nano"};
        String tempS[] = new String[FaktorenF.length];
        for (int i = 0; i < FaktorenF.length; i++) {
            tempS[i] = Float.toString(FaktorenF[i]);
        }//Vorfaktoren definieren werden später in die Einheiten eingebunden

        Spannung = new String[3][FaktorenS.length];
        Spannung[0] = new String[]{"Spannung U", "Volt"};

        Stromstrarke = new String[3][FaktorenS.length];
        Stromstrarke[0] = new String[]{"Stromstärke I", "Ampere"};

        Zeit = new String[3][FaktorenS.length];
        Zeit[0] = new String[]{"Zeit t", "Sekunde"};

        Ladungsmenge = new String[3][FaktorenS.length];
        Ladungsmenge[0] = new String[]{"Ladungsmenge Q", "Coulomb"};

        Leistung = new String[3][FaktorenS.length];
        Leistung[0] = new String[]{"Leistung P", "Watt"};

        Wiederstand = new String[3][FaktorenS.length];
        Wiederstand[0] = new String[]{"Wiederstand R", "Ohm"};

        Amplitude = new String[3][FaktorenS.length];
        Amplitude[0] = new String[]{"Amplitude u", "Volt"};

        Frequenz = new String[3][FaktorenS.length];
        Frequenz[0] = new String[]{"Frequenz f", "Hertz"};

        SpezWiderstand = new String[3][FaktorenS.length];
        SpezWiderstand[0] = new String[]{"Spez Widerstand p", "Ω*m"};

        LeiterLange = new String[3][FaktorenS.length];
        LeiterLange[0] = new String[]{"Leiterlänge L", "m"};

        Querschnittsflache = new String[3][FaktorenS.length];
        Querschnittsflache[0] = new String[]{"Leiterquerschnitt A", "m^2"};

        Temperaturkoeffizient = new String[3][FaktorenS.length];
        Temperaturkoeffizient[0] = new String[]{"Temperaturkoeffizient ϑ", "1/K"};

        Temperatur = new String[3][FaktorenS.length];
        Temperatur[0] = new String[]{"Temperatur ϑ", "Kelvin"};

        KapazitatPlattenkondensator = new String[3][FaktorenS.length];
        KapazitatPlattenkondensator[0] = new String[]{"Kapazität C", "Farad"};

        Dielektrizitatszahl = new String[3][FaktorenS.length];
        Dielektrizitatszahl[0] = new String[] {"Dielektrizitätszahl ε", "F/m"};

        Flussdichte = new String[3][FaktorenS.length];
        Flussdichte[0] = new String[] {"Flussdichte B", "Tesla"};

        PermeabilitatFaktorenF = new float[] {0.999992f, 1f, 0f};
        PermeabilitatFaktorenS = new String[] {"Benzol", "Vakuum", "Supraleiter"};
        Permeabilitat = new String[3][PermeabilitatFaktorenS.length];
        Permeabilitat[0] = new String[] {"Permeabilität ρ", "H/m"};
        Permeabilitat[1] = PermeabilitatFaktorenS;
        String[] tempPString = new String[PermeabilitatFaktorenS.length];
        for (int h=0; h<tempPString.length; h++) {tempPString[h] = PermeabilitatFaktorenS[h];}
        Permeabilitat[2] = tempPString;

        Verschiebungsstrome = new String[3][FaktorenS.length];
        Verschiebungsstrome[0] = new String[] {"Verschiebungsströme H", "A/m"};

        Kraft = new String[3][FaktorenS.length];
        Kraft[0] = new String[] {"Kraft F", "Newton"};

        Winkel = new String[3][FaktorenS.length];
        Winkel[1] = new String[] {"Faktor 1"};
        Winkel[2] = new String[] {"1"};
        Winkel[0] = new String[] {"Gradmaß", "Grad"};

        Indutkivitat = new String[3][FaktorenS.length];
        Indutkivitat[0] = new String[] {"Indutivität L", "Henry"};

        Anzahl = new String[3][FaktorenS.length];
        Anzahl[1] = new String[] {"Faktor 1"};
        Anzahl[2] = new String[] {"1"};
        Anzahl[0] = new String[] {"Anzahl n", ""};

        IndDurchOhm = new String[3][FaktorenS.length];
        IndDurchOhm[0] = new String[] {"L/R", "H/Ohm"};
        //alle einheiten definieren

        ArrayList<String[][]> einheitenList = new ArrayList<String[][]>();
        einheitenList.add(Spannung);
        einheitenList.add(Stromstrarke);
        einheitenList.add(Zeit);
        einheitenList.add(Ladungsmenge);
        einheitenList.add(Leistung);
        einheitenList.add(Wiederstand);
        einheitenList.add(Amplitude);
        einheitenList.add(Frequenz);
        einheitenList.add(SpezWiderstand);
        einheitenList.add(LeiterLange);
        einheitenList.add(Querschnittsflache);
        einheitenList.add(Temperaturkoeffizient);
        einheitenList.add(Temperatur);
        einheitenList.add(KapazitatPlattenkondensator);
        einheitenList.add(Dielektrizitatszahl);
        einheitenList.add(Flussdichte);
        //Permeabilitat
        einheitenList.add(Verschiebungsstrome);
        einheitenList.add(Kraft);
        //Winkel
        einheitenList.add(Indutkivitat);
        //Anzahl
        einheitenList.add(IndDurchOhm);

        for (String[][] item : einheitenList) {
            item[1] = FaktorenS;
            item[2] = tempS;

        }//durchläuft liste und fügt die vorfaktoren hinzu
    }
    public String[][] getSpannung() {
        return Spannung;
    }

    public float getFactorByName(String Faktor) {//gibt den float des Faktors wieder, anhand des Namens
        for (int i = 0; i < FaktorenF.length; i++) {
            if (Faktor.equals(FaktorenS[i])) {
                return FaktorenF[i];
            }
        }
        for (int i = 0; i < PermeabilitatFaktorenS.length; i++) {
            if (Faktor.equals(PermeabilitatFaktorenS[i])) {
                return PermeabilitatFaktorenF[i];
            }
        }
        if (Faktor.equals("1")) {
            return 1;
        }
        return 1f;
    }

    public String[][] getEinheitByFormelzeichen(String zeichen) {//gibt die richtige einheit für jedes Formelzeichen wieder
        switch(zeichen) {
            case "P":
                return Leistung;
            case "U":
                return Spannung;
            case "I":
                return Stromstrarke;
            case "t":
                return Zeit;
            case "Q":
                return Ladungsmenge;
            case "R":
                return Wiederstand;
            case "u":
                return Amplitude;
            case "μ":
                return Amplitude;
            case "f":
                return Frequenz;
            case "p":
                return SpezWiderstand;
            case "A":
                return Querschnittsflache;
            case "α":
                return Temperaturkoeffizient;
            case "ϑ":
                return Temperatur;
            case "C":
                return KapazitatPlattenkondensator;
            case "ε":
                return Dielektrizitatszahl;
            case "d":
                return LeiterLange;
            case "B":
                return Flussdichte;
            case "ρ":
                System.out.println("Permeabilität");
                return Permeabilitat;
            case "H":
                return Verschiebungsstrome;
            case "l":
                return LeiterLange;
            case "F":
                return Kraft;
            case "β":
                return Winkel;
            case "L":
                return Indutkivitat;
            case "N":
                return Anzahl;
            case "φ":
                return Winkel;
            case "Z":
                return Wiederstand;
            case "r":
                return IndDurchOhm;



        }
        return null;
    }
    public String[] getFaktorenS() {
        return FaktorenS;
    }

    public float[] getFaktorenF() {
        return FaktorenF;
    }
}
