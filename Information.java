import java.util.ArrayList;

public class Information {
    public String[][] f1;
    public String[][] f2;
    public String[][] f3;
    public String[][] f4;
    public String[][] f5;
    public String[][] f6;
    public String[][] f7;
    public String[][] f8;
    public String[][] f9;
    public String[][] f10;
    public String[][] f11;
    public String[][] f12;
    public String[][] f13;
    public String[][] f14;
    public String[][] f15;
    public String[][] f16;
    public String[][] f17;
    public String[][] f18;
    public String[][] f19;
    public String[][] f20;//20 Arrays für 20 formeln


    public static ArrayList<String[][]> data;//alle werden zu dieser Liste hinzugefügt

    public Information() {

        f1 = new String[][] {{"1.10 Elektrische_Stromstärke"}, {Texte.f1}, {"I=Q/t", "Q=I*t", "t=Q/I"}};
        f2 = new String[][] {{"1.16 Elektrische_Leistung"}, {Texte.f2}, {"P=U*I", "U=P/I", "I=P/U"}};
        f3 = new String[][] {{"1.17 Ohmsche Gesetz"}, {Texte.f3}, {"R=U/I", "U=R*I", "I=U/R"}};
        f4 = new String[][] {{"1.18 Sinusspannung"}, {Texte.f4}, {"μ=u*sin(2*π*f*t)", "u=μ/(sin(2*π*f*t))", "f=ain(μ/u)/2/π/t", "t=ain(μ/u)/2/π/f"}};
        f5 = new String[][] {{"2.11 Widerstand drahtförmiger Leiter"}, {Texte.f5}, {"R=(p*l)/A", "p=(R*A)/l", "l=(R*A)/p", "A=(p*l)/R"}};
        f6 = new String[][] {{"2.15 Wiederstand temperaturabhängig"}, {Texte.f6}, {"R1=R2*(1+α*ϑ)", "R2=R1/(1+α*ϑ)", "α=(R1/R2)-ϑ-1", "ϑ=(R1/R2)-α-1"}};
        f7 = new String[][] {{"2.33 Teilspannung in Reihenschaltung"}, {Texte.f7}, {"U1=(R1/R2)*U2", "R1=(U1/U2)*R2", "R2=R1/(U1/U2)", "U2=U1/(R1/R2)"}};
        f8 = new String[][] {{"2.45 Stromteileregel"}, {Texte.f8}, {"R=(R1*R2)/(R1+R2)", "R1=(R*R2)/(R-R2)", "R2=(R*R1)/(R-R1)"}};
        f9 = new String[][] {{"3.14 Kapazität Plattenkondensator"}, {Texte.f9}, {"C=ε1*ε2*(A/d)", "ε1=I", "ε2=I", "A=I", "d=I"}};
        f10 = new String[][] {{"3.28 Parallelschaltung Kondensatoren"}, {Texte.f10}, {"Q1=C1*U", "C1=Q1/U", "U=Q1/C1"}};
        f11 = new String[][] {{"3.42 Aufladung eines Kondensators"}, {Texte.f11}, {"u=U*(1-e^(R*C/t))", "U=u/(1-e^(R*C/t))", "R=0", "C=0", "t=0"}};
        f12 = new String[][] {{"3.59 Magnetische Flussdichte"}, {Texte.f12}, {"B=ρ*H", "ρ=B/H", "H=B/ρ"}};
        f13 = new String[][] {{"3.63 Magnetischer Widerstand des Kerns"}, {Texte.f13}, {"R=l/(ρ*A)", "l=R*ρ*A", "ρ=(l/R)/A", "A=(l/R)/ρ"}};
        f14 = new String[][] {{"3.83 Kraft Leiter im Magnetfeld"}, {Texte.f14}, {"F=I*L*B*sin(β)", "I=F/(sin(β)*B*L)", "L=F/(sin(β)*I*B)", "B=F/(I*L*sin(β))", "β=ain(F/(I*L*B))"}};
        f15 = new String[][] {{"3.92 Selbstinduktion"}, {Texte.f15}, {"L=(ρ*N*A)/l", "ρ=L*l/(N*A)*", "N=L*l/(ρ*A)", "A=L*l/(ρ*N)", "l=(ρ*N*A)/L"}};
        f16 = new String[][] {{"3.116 Ausschaltvorgang Spule"}, {Texte.f16}, {"u=0-U*e^(0-(t/r))", "U=0-(u/(e^(0-(t/r))))", "t=0", "r=0"}};
        f17 = new String[][] {{"4.22 Leistung bei Wechselstrom"}, {Texte.f17}, {"P=U*I*cos(φ)", "U=P/(I*cos(φ))", "I=P/(U*cos(φ))", "φ=aos(P/(U*I))"}};
        f18 = new String[][] {{"4.28 Resonanzfrequenz"}, {Texte.f18}, {"f=1/(sqrt(2*π*L*C))", "L=((1/f)^2)/2/π/C", "C=((1/f)^2)/2/π/L"}};
        f19 = new String[][] {{"4.49 kompl. Wiederstand Induktor"}, {Texte.f19}, {"Z=2*π*f*L", "f=Z/(2*π*L)", "L=Z/(2*π*f)"}};
        f20 = new String[][] {{"4.50 Impedanz Kondensator"}, {Texte.f20}, {"Z=1/(2*π*f*C)", "f=1/(Z*2*π*C)", "C=1/(f*Z*2*π)"}};
        //Arrays initialisieren und alle Formeln eintragen

        data = new  ArrayList<String[][]>();
        data.add(f1);
        data.add(f2);
        data.add(f3);
        data.add(f4);
        data.add(f5);
        data.add(f6);
        data.add(f7);
        data.add(f8);
        data.add(f9);
        data.add(f10);
        data.add(f11);
        data.add(f12);
        data.add(f13);
        data.add(f14);
        data.add(f15);
        data.add(f16);
        data.add(f17);
        data.add(f18);
        data.add(f19);
        data.add(f20);
    }

    public String getName(int FormelIndex) {
        for (int i=0; i<data.size(); i++) {
            if (i==FormelIndex) {
                return data.get(i)[0][0];
            }
        }
        return "name not found";
    }//findet richtige Formel

    public String getText(int FormelIndex) {
        for (int i=0; i<data.size(); i++) {
            if (i==FormelIndex) {
                return data.get(i)[1][0];
            }
        }
        return "text not found";
    }//findet richtigen Text

    public String[] getFirstFormulas() {
        String[] tempS = new String[data.size()];
        for (int i=0; i<data.size(); i++) {
            tempS[i] = data.get(i)[2][0];
        }
        return tempS;
    }//findet die richtige Formel

    public String[] getFormulasByIndex(int index) {
        return data.get(index)[2];
    }//gibt alle Formeln wieder



}
