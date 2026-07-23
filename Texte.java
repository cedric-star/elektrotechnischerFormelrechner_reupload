import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

public class Texte {
    public static String f1 = "Die elektrische Stromstärke gibt dir an, wie viel Ladung in einer bestimmten Zeit durch einen Leiter fließt. Die Ladung Q wird dir in Coulomb (C) angegeben. Daraus ergibt sich Ampere = Coulomb : Sekunden.";
    public static String f2 = "Die elektrische Leistung gibt dir an, wie viel elektrische Energie in einer gewissen Zeit umgesetzt wird. Sie beschreibt sozusagen den Energieverbrauch der Verbraucher. Grundsätzlich wird die elektrische Leistung (für Gleichstrom) P mit dem Produkt aus Spannung U und Stromstärke I berechnet.";
    public static String f3 = "Das Ohmsche Gesetz gibt den Zusammenhang zwischen Strom, Spannung und Widerstand an. Dabei lassen sich die drei Grundgrößen berechnen, wenn mindestens zwei davon gegeben sind. Das Gesetz besagt, wenn an einem Objekt eine Spannung angelegt wird, ändert sich der hindurchfließende elektrische Strom proportional, also konstant, zur Spannung. Die Spannung U hängt also mit dem Strom I zusammen. Und zwar so, dass wenn du die Spannung vergrößert, auch die Stromstärke ansteigt.";
    public static String f4 = "Viele Wechselspannungen haben einen sinusförmigen Spannungsverlauf und können dann als Sinusspannung bezeichnet werden. Der charakteristische Sinusverlauf ergibt sich durch die Drehbewegung, mit der im Wechselstromgenerator eine Leiterschleife mit konstanter Winkelgeschwindigkeit im Magnetfeld bewegt wird und dabei eine Spannung induziert wird. Für die zeitliche Abhängigkeit einer Sinusspannung mit Amplitude μ/u und Frequenz f sowie der Periodendauer t gilt: μ=u*sin(2*π*f*t)";
    public static String f5 = "Der elektrische Widerstand drahtförmiger Leiter ist proportional zu ihrer Länge L und umgekehrt proportional zu ihrer Querschnittsfläche A. Der Faktor ρ heißt spezifischer Widerstand und ist eine Werkstoffeigenschaft. Der spezifische Widerstand eines Leiterwerkstoffs ist aber keine Konstante, sondern abhängig von der Temperatur. Die Einheit von ρ ist formal 1Ωm";
    public static String f6 = "Die Formel beschreibt den Widerstand eines elektrischen Leiters bei einer Temperatur ϑ, ausgedrückt durch seine Widerstandswerte bei einer Referenztemperatur, typischerweise 20 °C. Wenn α positiv ist, bedeutet das, dass der Widerstand bei steigender Temperatur zunimmt. Wenn α negativ ist, sinkt der Widerstand bei steigender Temperatur.";
    public static String f7 = "Diese Formel besagt, dass das Verhältnis der Spannung über einem bestimmten Widerstand R1 zur Gesamtspannung U2 gleich dem Verhältnis des Widerstands R1 zum Gesamtwiderstand R2 ist.";
    public static String f8 = "Wenn zwei Widerstände R1 und R2 parallel geschaltet sind, ist der Gesamtwiderstand kleiner als der kleinste Einzelwiderstand. Die Formel berechnet diesen Gesamtwiderstand, indem sie die Produkt-Summe-Regel anwendet.Die Formel ist nützlich, um den äquivalenten Widerstand von Widerständen in parallelen Schaltungen zu berechnen, was häufig in elektrischen Schaltungen und Netzwerken erforderlich ist";
    public static String f9 = "Die Formel beschreibt die Kapazität C eines Plattenkondensators. Die Kapazität ist also direkt proportional zur Fläche der Platten und zur Permittivität des Dielektrikums und umgekehrt proportional zum Abstand zwischen den Platten.";
    public static String f10 = "In einer Parallelschaltung von Plattenkondensatoren haben alle Kondensatoren die gleiche Spannung U an ihren Anschlüssen. Die gespeicherte Ladung Q für jeden Kondensator wird durch diese Produktformel berechnet.";
    public static String f11 = "Die Formel beschreibt die Spannung u in einem aufgeladenen RC-Kreis zu einem bestimmten Zeitpunkt t. Dabei ist U die maximale Spannung die der Kondensator erreichen kann.";
    public static String f12 = "Die Formel beschreibt die Beziehung zwischen der Magnetfeldstärke und der magnetischen Feldstärke durch die Permeabilität des Materials. Die Permeabilität ist eine Konstante und Abhängig vom Material.";
    public static String f13 = "Die Formel beschreibt den magnetischen Widerstand eines Materials. Diese Größe ist analog zum elektrischen Widerstand in einem Stromkreis, jedoch im Kontext von Magnetfeldern. Die Formel zeigt, wie der magnetische Widerstand eines Materials von seinen physikalischen Eigenschaften abhängt.";
    public static String f14 = "Die Formel beschreibt die Größe der Lorentzkraft, die auf einen stromdurchflossenen Leiter in einem Magnetfeld wirkt. Die Lorentzkraft F auf einen geraden Leiter in einem Magnetfeld ist proportional zur Größe des Stroms, der Länge des Leiters im Magnetfeld, und der Stärke des Magnetfeldes. ";
    public static String f15 = "Die Formel berechnet die Induktivität einer Spule basierend auf ihrer Anzahl an Windungen, der Querschnittsfläche, der Länge und der Permeabilität. Eine höhere Anzahl an Windungen, eine größere Querschnittsfläche und eine geringere Länge erhöhen die Induktivität der Spule.";
    public static String f16 = "Die Formel beschreibt die Spannung über eine Induktivität in einem RL-Kreis, während das Abschaltvorgangs. Die Formel zeigt, dass die Spannung über der Induktivität exponentiell mit der Zeit abnimmt.";
    public static String f17 = "Die Formel berechnet die Wirkleistung P in einem Schaltkreis der an einer Wechselspannung liegt. Bei der Berechnung für den Gleichstrom würde der cosinus wegfallen.";
    public static String f18 = "Die Formel beschreibt eine Resonanzfrequenz eines Schwingkreises bestehend aus einemInduktor und einem Kondensator. Die Resonanzfrequenz ist die Frequenz, bei der der Schwingkreis am stärksten schwingt, da die Energie zwischen dem Induktor und dem Kondensator optimal ausgetauscht wird.";
    public static String f19 = "Zusammengefasst beschreibt die Formel den Widerstand eines Induktors, der im Wechselstromkreis eine Phasenverschiebung zwischen Spannung und Strom verursacht. Eigentlich zeigt die reelle Zahl j (j^2 = -1) an, dass der Widerstand phasengeschoben ist, wird aber der einfachheit rausgestrichen.";
    public static String f20 = "Die Formel beschreibt die Impedanz eines Kondensators in einem Wechselstromkreis. Sie ist im Allgemeinen komplex und wird in der Wechselstromtechnik verwendet, um den Widerstand eines Kondensators gegen den Wechselstrom zu beschreiben. Eigentlich zeigt die reelle Zahl j (j^2 = -1) an, dass der Widerstand phasengeschoben ist, wird aber der einfachheit rausgestrichen.";
    //ein Text = ein String

    public static ArrayList<String> stringFormat(String s) {//spaltet String auf und speichert einzelne Teile in einer Liste
        String[] sAr = s.split("");
        ArrayList<String> sList = new ArrayList<String>();
        int txtLength = 90;
        System.out.println(Arrays.toString(sAr));
        for (int i = 0; i < sAr.length; i+=txtLength) {
            StringBuilder sb = new StringBuilder();
            for (int j=i; j<(txtLength+i); j++) {
                if (j<sAr.length) {
                    sb.append(sAr[j]);
                }
                else {
                    break;
                }
            }
            System.out.println(sb.toString());
            sList.add(sb.toString());
            //sb.delete(0, sb.length());
        }
        System.out.println(sList.toString());
        return sList;
    }
}
