import javax.swing.*;
import java.util.ArrayList;
import java.util.Arrays;

public class calcForm {
    public static String regexAll = "([a-zA-Z]([0-9])?)|([α-ωΑ-Ω]([0-9])?)";//erkennt Buchstaben (auch grichische) mit Indizes

    //gibt die richtige Formel für ein Formelzeichen wieder
    public static String[] findFormula(String searchVar, String[]formulasArr) {
        for (int i = 0; i< formulasArr.length; i++) {
            String[] tempStr = formulasArr[i].split("");
            if (tempStr[0].equals(searchVar)) {
                return tempStr;
            }
            if ((tempStr[0]+tempStr[1]).equals(searchVar)) {
                return tempStr;
            }
        }
        return null;
    }

    //baut Liste auf, in der die Formelzeichen mit der richtigen Eingabe erstzt werden
    public static ArrayList<String> findSolution(String[] originalFormulaArr, String[]correctFormulaArr, int indexOfVar, ArrayList<String> inputFields) {
        ArrayList<String> originalFormulaList = new ArrayList<String>();
        ArrayList<String> correctFormulaList = new ArrayList<String>();

        for (String s: originalFormulaArr) {originalFormulaList.add(s);}
        for (String s: correctFormulaArr) {correctFormulaList.add(s);}
        //baut Listen auf

        originalFormulaList = connectVarsAndIndizes(originalFormulaList);
        correctFormulaList = connectVarsAndIndizes(correctFormulaList);
        //verbindet Variable mit Index zu einem Element

        String[] tmpArr1 = new String[originalFormulaList.size()];
        for (int i=0; i<originalFormulaList.size(); i++) {
            tmpArr1[i] = originalFormulaList.get(i);}

        int anzVars = anzVarsInFormula(tmpArr1);
        String[][] inputVars = new String[2][anzVars];

        //sin asin cos acos wurzel und pi rauslöschen
        int sinIndex = 1000;
        int ainIndex = 2000;
        int cosIndex = 3000;
        int aosIndex = 4000;
        int sqrtIndex = 5000;
        for (int i=0; i<correctFormulaList.size(); i++) {
            if(correctFormulaList.get(i).equals("π")) {
                correctFormulaList.set(i, Double.toString(Math.PI));
            }
            if(correctFormulaList.get(i).equals("e")) {
                correctFormulaList.set(i, Double.toString(Math.E));
            }
            if((correctFormulaList.get(i).equals("s")||correctFormulaList.get(i).equals("a")||correctFormulaList.get(i).equals("c"))&&(correctFormulaList.get(i+1).equals("i")||correctFormulaList.get(i+1).equals("o"))) {
                System.out.println("winkelfunktion");

                if (correctFormulaList.get(i).equals("s")) {sinIndex = i;}
                if (correctFormulaList.get(i).equals("c")) {cosIndex = i;}
                if (correctFormulaList.get(i).equals("a")) {
                    if (correctFormulaList.get(i + 1).equals("i")) {
                        ainIndex = i;}
                    if (correctFormulaList.get(i + 1).equals("o")) {
                        aosIndex = i;}
                }
                correctFormulaList.remove(correctFormulaList.get(i));
                correctFormulaList.remove(correctFormulaList.get(i));
                correctFormulaList.remove(correctFormulaList.get(i));

            }
            if (correctFormulaList.get(i).equals("s")&&correctFormulaList.get(i+1).equals("q")) {
                sqrtIndex = i;
                correctFormulaList.remove(correctFormulaList.get(i));
                correctFormulaList.remove(correctFormulaList.get(i));
                correctFormulaList.remove(correctFormulaList.get(i));
                correctFormulaList.remove(correctFormulaList.get(i));
            }
        }
        for (int i=0; i<originalFormulaList.size(); i++) {
            if(originalFormulaList.get(i).equals("π")) {
                originalFormulaList.set(i, Double.toString(Math.PI));
            }
            if (originalFormulaList.get(i).equals("e")) {
                originalFormulaList.set(i, Double.toString(Math.E));
            }
            if(originalFormulaList.get(i).equals("s")||originalFormulaList.get(i).equals("a")||originalFormulaList.get(i).equals("c")) {
                if (i+1<originalFormulaList.size()&&originalFormulaList.get(i+1).equals("i")) {
                    originalFormulaList.remove(originalFormulaList.get(i));
                    originalFormulaList.remove("i");
                    originalFormulaList.remove("n");
                }
                if (i+1<originalFormulaList.size()&&originalFormulaList.get(i+1).equals("o")) {
                    originalFormulaList.remove(originalFormulaList.get(i));
                    originalFormulaList.remove("o");
                    originalFormulaList.remove("s");
                }
            }
            if (originalFormulaList.get(i).equals("s")) {
                if (i+1<originalFormulaList.size()&&originalFormulaList.get(i+1).equals("q")) {
                    originalFormulaList.remove(originalFormulaList.get(i));
                    originalFormulaList.remove("q");
                    originalFormulaList.remove("r");
                    originalFormulaList.remove("t");

                }
            }
        }

        int k=0;
        ArrayList<String> varsVorhanden = new ArrayList<String>();
        for (int i = 0; i<originalFormulaList.size(); i++) {
            if ((originalFormulaList.get(i).matches(regexAll))&&(!isVarVorhanden(varsVorhanden, originalFormulaList.get(i)))) {
                varsVorhanden.add(originalFormulaList.get(i));
                inputVars[0][k] = originalFormulaList.get(i);
                k++;
            }
        }//baut liste mit gefundenen vaiablen auf
        for (int i=0; i<inputVars[0].length; i++) {
            inputVars[1][i]=inputFields.get(i);
        }
        ArrayList<String> formulaSolvedList = new ArrayList<String>();//die Liste die stückweise aufgebaut wird

        for (int i=0; i<correctFormulaList.size(); i++) {
            if (correctFormulaList.get(i).matches(regexAll)) {
                for (int j=0; j<inputVars[0].length; j++) {
                    if (correctFormulaList.get(i).equals(inputVars[0][j])) {
                        formulaSolvedList.add(inputVars[1][j]);
                    }
                }
            }
            else {
                formulaSolvedList.add(correctFormulaList.get(i));
            }
        }

        //sinus / arcsinus wieder hinzufügen
        if (sinIndex != 1000) {
            System.out.println("sinus bein index: "+sinIndex);
            formulaSolvedList.add(sinIndex, "n");
            formulaSolvedList.add(sinIndex, "i");
            formulaSolvedList.add(sinIndex, "s");}
        if (ainIndex != 2000) {
            System.out.println("arcussinus bein index: "+ainIndex);
            formulaSolvedList.add(ainIndex, "n");
            formulaSolvedList.add(ainIndex, "i");
            formulaSolvedList.add(ainIndex, "a");}
        System.out.println(cosIndex);
        if (cosIndex != 3000) {
            System.out.println("cosinus bein index: "+cosIndex);
            formulaSolvedList.add(cosIndex, "s");
            formulaSolvedList.add(cosIndex, "o");
            formulaSolvedList.add(cosIndex, "c");}
        if (aosIndex != 4000) {
            System.out.println("arcuscosinus bein index: "+aosIndex);
            formulaSolvedList.add(aosIndex, "s");
            formulaSolvedList.add(aosIndex, "o");
            formulaSolvedList.add(aosIndex, "a");}
        if (sqrtIndex != 5000) {
            System.out.println("Wurzel bei Index: "+sqrtIndex);
            formulaSolvedList.add(sqrtIndex, "t");
            formulaSolvedList.add(sqrtIndex, "r");
            formulaSolvedList.add(sqrtIndex, "q");
            formulaSolvedList.add(sqrtIndex, "s");


        }
        //alles vorm = entfernen
        boolean vormGleichzeichen = true;
        for (int i=0; i<formulaSolvedList.size(); i++) {
            System.out.println(formulaSolvedList.get(i));
            if (formulaSolvedList.getFirst().equals("=")) {
                formulaSolvedList.removeFirst();
                return formulaSolvedList;
            }
            else {
                i=0;
                formulaSolvedList.removeFirst();
            }
        }
        return formulaSolvedList;
    }

    //verbindet innheralb einer Liste eine Variable mit ihrem Index (falls vorhanden)
    public static ArrayList<String> connectVarsAndIndizes(ArrayList<String> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).matches("[a-zA-Z]")||list.get(i).matches("[Α-Ωα-ω]")) {
                if (i+1!=list.size()&&list.get(i+1).matches("[0-9]")) {
                    list.set(i, list.get(i)+list.get(i+1));
                    list.set(i+1, "delete this item!!!");//gefundenes item zum löschen
                }
            }
        }
        for (int k=0; k< list.size(); k++) {
            if (list.get(k).equals("delete this item!!!")) {
                list.remove(k);
            }
        }//löscht items entgültig
        return list;
    }

    //findet in einer formel den index der zu schließenden klammer (wichtig für rekursives Klammerauflösen)
    public static int findIndexOfBracket(ArrayList<String> list, int indexOpeningBr) {
        int index =0;
        int opCounter =0;
        for (int i=0; i<list.size(); i++) {
            if (list.get(i).equals("(")) {opCounter++;}
            if (list.get(i).equals(")")) {
                if(opCounter == 0) {
                    return i;
                }
                else {
                    opCounter--;
                }
            }
        }
        return 0;
    }

    //übernimmt Liste von findSolution und rechnet die liste aus --> float
    public static float calcSolution(ArrayList<String> formAr) {
        if (formAr.size() == 0) {//Abbruchbedingung für Rekursion
            return 0;
        }
        for (int i = 0; i < formAr.size(); i++) {//rechnet alle wurzeln aus
            if (formAr.get(i).equals("s")) {
                if (formAr.get(i+1).equals("q")) {
                    formAr.remove(i);//s
                    formAr.remove(i);//q
                    formAr.remove(i);//r
                    formAr.remove(i);//t
                    formAr.remove(i);//(
                    int indexOfLastBracket = formAr.indexOf(")");
                    System.out.println("index der richtigen klammer zu: "+indexOfLastBracket);
                    formAr.remove(indexOfLastBracket);
                    System.out.println("wurzelformel nach löschen: "+formAr.toString());

                    ArrayList<String> tempFormAr = new ArrayList<String>();
                    //von dieser ( bis zur letzten ) liste calcen

                    for (int j=i; j<indexOfLastBracket; j++) {
                        tempFormAr.add(formAr.remove(i));

                    }
                    //rekursion: calcSolution wird aufgerufen
                    formAr.add(i, Double.toString(Math.sqrt(calcSolution(tempFormAr))));

                }
            }
        }

        for (int i = 0; i < formAr.size(); i++) {//rechnet Winkelfunktionen aus
            if ((formAr.get(i).equals("s")||formAr.get(i).equals("c")||formAr.get(i).equals("a")&&(formAr.get(i+1).equals("i")||formAr.get(i+1).equals("o")))) {
                String operation = "";
                if(formAr.get(i).equals("s")&&formAr.get(i+1).equals("i")) {operation="sin";}
                else if (formAr.get(i).equals("c")) {operation="cos";}
                else {
                    if (formAr.get(i+1).equals("i")) {operation="ain";}
                    else if (formAr.get(i+1).equals("o")) {operation="aos";}
                }

                formAr.remove(i);//s
                formAr.remove(i);//i
                formAr.remove(i);//n
                formAr.remove(i);//(
                int indexOfLastBracket = findIndexOfBracket(formAr, i);
                formAr.remove(indexOfLastBracket);
                ArrayList<String> tempFormAr = new ArrayList<String>();

                for (int j=i; j<indexOfLastBracket; j++) {
                    tempFormAr.add(formAr.remove(i));

                }

                switch (operation) {//prüft und rechnet die richtige Winkelfunktion
                    case "sin":
                        formAr.add(i, Double.toString(Math.sin(Math.toRadians(calcSolution(tempFormAr)))));
                        break;
                    case "ain":
                        formAr.add(i, Double.toString(Math.toDegrees(Math.asin(calcSolution(tempFormAr)))));
                        break;
                    case "cos":
                        formAr.add(i, Double.toString(Math.cos(Math.toRadians(calcSolution(tempFormAr)))));
                        break;
                    case "aos":
                        formAr.add(i, Double.toString(Math.toDegrees(Math.acos(calcSolution(tempFormAr)))));
                        break;
                }
            }
        }

        for (int i = 0; i<formAr.size(); i++) {//löst normale Klammerausdrücke auf
            if (formAr.get(i).equals("(")) {
                formAr.remove(i);
                int indexOfLastBracket = findIndexOfBracket(formAr, i);
                formAr.remove(indexOfLastBracket);
                ArrayList<String> tempFormAr = new ArrayList<String>();

                for (int j=i; j<indexOfLastBracket; j++) {
                    tempFormAr.add(formAr.remove(i));
                }

                formAr.add(i, Float.toString(calcSolution(tempFormAr)));//fügt die Lösung des Klammerinhaltes hinzu
            }
        }

        for (int i = 0; i<formAr.size(); i++) {//rechnet Potenzen aus
            if (formAr.get(i).equals("^")) {
                String t1 = formAr.remove(i-1);
                String tt = formAr.remove(i-1);
                String t2 = formAr.remove(i-1);
                Float sol = 0f;

                sol = (float) Math.pow(Float.parseFloat(t1), Float.parseFloat(t2));

                formAr.add(i-1, sol.toString());
                //System.out.println("Potenzieren neue Foreml: "+formAr.toString());
            }
        }

        for (int i = 0; i < formAr.size(); i++) {//Punktrechnung
            if (formAr.get(i).matches("[*/]")) {
                String t1 = formAr.remove(i-1);
                String tt = formAr.remove(i-1);
                String t2 = formAr.remove(i-1);
                Float sol = 0f;
                if (tt.equals("*")) {
                    sol = Float.parseFloat(t1) * Float.parseFloat(t2);
                    System.out.println(t1+" * "+t2);
                }
                if (tt.equals("/")) {
                    sol = Float.parseFloat(t1) / Float.parseFloat(t2);
                }
                formAr.add(i-1, sol.toString());
                //System.out.println("neue formel: "+formAr.toString());
                i=0;
            }
        }

        for (int i = 0; i < formAr.size(); i++) {//Strichrechnung
            if (formAr.get(i).matches("[+\\-]")) {
                String t1 = formAr.remove(i-1);
                String tt = formAr.remove(i-1);
                String t2 = formAr.remove(i-1);
                Float sol = 0f;
                if (tt.equals("+")) {
                    sol = Float.parseFloat(t1) + Float.parseFloat(t2);
                }
                if (tt.equals("-")) {
                    sol = Float.parseFloat(t1) - Float.parseFloat(t2);
                }
                formAr.add(i-1, sol.toString());
                i=0;
            }
        }

        return Float.parseFloat(formAr.getFirst().toString());
    }

    //ermittelt die Anzahl der Variablen in einer Formel
    public static int anzVarsInFormula(String[] formula) {
        System.out.println("input: "+Arrays.toString(formula));
        int anzVars = 0;
        ArrayList<String> varsFound = new ArrayList<String>();//baut liste aus gefundenen Zeichen auf

        for (int i = 0; i < formula.length; i++) {

           if (formula[i].matches(regexAll)) {
               String tmpVar = formula[i];
               System.out.println("tmpVar: "+tmpVar);
               if (!isVarVorhanden(varsFound, formula[i])) {varsFound.add(formula[i]);}
           }
        }
        anzVars = varsFound.size();//nun wird aus der Liste Zeichen wie sin oder pi wieder entfernt
        for (int i=0; i<varsFound.size(); i++) {
            if (varsFound.get(i).equals("π")) {
                anzVars -=1;
            }
            if (varsFound.get(i).equals("e")) {
                anzVars -=1;
            }
            if ((varsFound.get(i).equals("s")||varsFound.get(i).equals("a")||varsFound.get(i).equals("c"))&&(varsFound.get(i+1).equals("i")||varsFound.get(i+1).equals("o"))) {
                anzVars -=3;
            }
            if (varsFound.get(i).equals("s")&&varsFound.get(i+1).equals("q")&&varsFound.get(i+2).equals("r")) {
                anzVars -=4;
            }
        }
        return anzVars;
    }

    //prüft ob eine Variable in einer Liste vorhanden ist (wichtig für anzVarsInFormula um gleiche Variablen nicht doppelt zu zählen)
    public static boolean isVarVorhanden(ArrayList<String> list, String var) {
        for (String s:list) {
            if (var.equals(s)) {
                return true;
            }
        }
        return false;
    }

    //bildet einen Array als formel aus einfachem String
    public static String[] formulaToStringAr(String formula) {
        String[] temp = formula.split("");

        ArrayList<String> tempL = new ArrayList<String>();
        boolean vorherigesgefunden = false;
        for (int i=0; i<temp.length; i++) {
            if ((temp[i].matches("[a-zA-Z]"))&&((i+1)< temp.length)) {
                if (temp[i + 1].matches("[0-9]")) {
                    tempL.add(temp[i] + temp[i + 1]);
                    vorherigesgefunden = true;
                }
                else {
                    if (!vorherigesgefunden) {
                        tempL.add(temp[i]);}
                    vorherigesgefunden =false;
                }
            }
            else {
                if (!vorherigesgefunden) {
                    tempL.add(temp[i]);}
                vorherigesgefunden =false;
            }
        }
        return tempL.toArray(new String[tempL.size()]);
    }
}
