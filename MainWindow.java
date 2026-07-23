import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Arrays;
//benötigte Bibliotheken importiert

public class MainWindow extends JFrame {
    //diese UI-Komponenten werden z.T von der MainWindow.form Datei erstellt!
    private JComboBox comboBox;
    private JButton calcButton;
    private JPanel panel1ain;
    private JLabel nameberschrift;
    private JPanel buttonLabel;
    private JPanel FormelzeichenLabel;
    private JTextField textField1;
    private JTextField textField2;
    private JPanel TextFeldLabel;
    private JRadioButton radioButton1;
    private JRadioButton radioButton2;
    private JRadioButton radioButton3;
    private JRadioButton radioButton4;
    private JRadioButton radioButton5;
    private JComboBox l1;
    private JComboBox l2;
    private JComboBox l3;
    private JComboBox l4;
    private JComboBox l5;
    private JTextField textField3;
    private JTextField textField4;
    private JTextField textField5;
    private JButton button1;
    private JLabel solutionLabel;
    private JLabel solution;

    private JLabel formelVorS;

    //speichern der einzelnen Felder für variablen in Listen
    ArrayList<JRadioButton> buttons = new ArrayList<JRadioButton>();
    ArrayList<JComboBox> labels = new ArrayList<JComboBox>();
    ArrayList<JTextField> textFields = new ArrayList<JTextField>();
    ArrayList<JLabel> einheitenliste =  new ArrayList<JLabel>();


    Information info;
    Einheiten einheit;
    private JLabel einheit1;
    private JLabel einheit2;
    private JLabel einheit3;
    private JLabel einheit4;
    private JLabel einheit5;
    private JButton infoTextButton;
    private JLabel ergebnusFormel;

    public MainWindow() {
        setContentPane(panel1ain);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1000, 600);
        setVisible(true);

        info = new Information();
        einheit = new Einheiten();
        //Objekte für Formeln und Einheiten erstellen

        for (int i=0; i<info.getFirstFormulas().length; i++) {//baut Combobox auf
            comboBox.addItem(info.getName(i));
        }

        buttons.add(radioButton1);
        buttons.add(radioButton2);
        buttons.add(radioButton3);
        buttons.add(radioButton4);
        buttons.add(radioButton5);
        labels.add(l1);
        labels.add(l2);
        labels.add(l3);
        labels.add(l4);
        labels.add(l5);
        textFields.add(textField1);
        textFields.add(textField2);
        textFields.add(textField3);
        textFields.add(textField4);
        textFields.add(textField5);
        einheitenliste.add(einheit1);
        einheitenliste.add(einheit2);
        einheitenliste.add(einheit3);
        einheitenliste.add(einheit4);
        einheitenliste.add(einheit5);//jetzt werden elemente erst zur liste hinzuefügt

        updateScreen();//läd screen mit neuer auswahl neu


        calcButton.addActionListener(new ActionListener() {//aktualisierenbutton gedrückt --> updatScreen
            public void actionPerformed(ActionEvent e) {
                int IndexOfFormel = comboBox.getSelectedIndex();
                String[] formeln = info.getFormulasByIndex(IndexOfFormel);
                updateScreen();
            }
        });

        infoTextButton.addActionListener(new ActionListener() {//infotextButton gedrückt --> Text und Bild anzeigen
            public void actionPerformed(ActionEvent e) {
                System.out.println("halloef");
                JFrame displayText = new JFrame("Infotext");
                ArrayList<String> textList = new ArrayList<String>();
                textList = Texte.stringFormat(info.getText(comboBox.getSelectedIndex()));
                JPanel jp = new JPanel();
                for (int i=0; i<textList.size(); i++) {
                    JLabel label = new JLabel(textList.get(i));

                    jp.add(label);
                }
                displayText.setContentPane(jp);
                displayText.setSize(700, 300);
                displayText.setVisible(true);

                JFrame showGraph = new JFrame("Grafik");
                int index = comboBox.getSelectedIndex();
                System.out.println("index picture: "+index);

                //DIESER PFAD MUSS BEI JEDEM SYSTEM EINZELN EINGESETZT WERDEN, KEIN RELATIVER PFAD MÖGLICH
                String pfad = "C:\\Users\\User\\IdeaProjects\\Elektrotechnische_Grundlagen\\src\\pictures\\";

                StringBuilder sb = new StringBuilder();
                sb.append(pfad);
                sb.append("bild");
                sb.append(index);
                sb.append(".png");

                ImageIcon ic = new ImageIcon(sb.toString());
                //showGraph.setSize(500, 500);
                showGraph.add(new JLabel(ic));
                showGraph.pack();
                if (index == 4) {showGraph.setTitle("Je länger der Leiter desto größer, je dicker der Leiter desto kleiner der Wiederstand.");}
                if (index == 13) {showGraph.setTitle("Die Stromwaage misst die Lorentzkraft am stromdurchflossenen Leiter.");}
                showGraph.setVisible(true);
            }
        });

        button1.addActionListener(new ActionListener() {//calc button rechnet Engaben aus
            public void actionPerformed(ActionEvent e) {
                System.out.println("______________________");
                String[] formeln = info.getFormulasByIndex(comboBox.getSelectedIndex());


                String temptxt = "";
                for (int j=0; j<buttons.size(); j++) {
                    if (buttons.get(j).isSelected()) {
                        temptxt = buttons.get(j).getText();
                    }
                }
                String[] rightFormula = calcForm.findFormula(temptxt, formeln);

                //Einheiten berücksichtigen: multipliziert eingabe mit Vorfaktor
                for (JTextField item : textFields) {
                    if(item.isVisible()) {
                        float tmpeinheit = (einheit.getFactorByName(labels.get(textFields.indexOf(item)).getSelectedItem().toString()));
                        float wert = Float.parseFloat(item.getText());
                        item.setText(Float.toString(tmpeinheit*wert));

                    }
                }

                ArrayList<String> inputsList = new ArrayList<String>();
                ArrayList<String> inputList = new ArrayList<String>();
                for (JTextField item : textFields) {//durchläuft und speichert eingaben
                    if (item.isVisible()) {
                        inputList.add(item.getText());
                    }
                }
                for (int i=0; i<buttons.size(); i++) {//sucht nach der ausgewählten Variable
                    if(buttons.get(i).isSelected()) {
                        StringBuilder build = new StringBuilder();
                        for (String s: rightFormula) {build.append(s);}
                        String[] newForm = calcForm.formulaToStringAr(formelVorS.getText());

                        String[] newRightForm = calcForm.formulaToStringAr(build.toString());
                        inputsList = calcForm.findSolution(newForm, newRightForm, i, inputList);
                        ergebnusFormel.setText(inputsList.toString());
                    }
                }

                float solutionF = calcForm.calcSolution(inputsList);//errechnet Lösung
                solution.setText(Float.toString(solutionF));

            }
        });

    }
    private void updateScreen() {//lädt screen neu
        String[] initDefault2 = info.getFormulasByIndex(comboBox.getSelectedIndex());
        int anzBut = 5;//max. 5 knöpfe für 5 variablen

        ArrayList<String> tmpList = new ArrayList<String>();
        for (String s: calcForm.formulaToStringAr(initDefault2[0])) {tmpList.add(s);}
        tmpList = calcForm.connectVarsAndIndizes(tmpList);
        String[] tmpar = new String[tmpList.size()];
        for (int h=0; h<tmpList.size(); h++) {tmpar[h] = tmpList.get(h);}


        int anzVars = calcForm.anzVarsInFormula(tmpar);
        for (int j=initDefault2.length; j<anzBut; j++) {
            buttons.get(j).setVisible(false);
            labels.get(j).setVisible(false);
            textFields.get(j).setVisible(false);
            einheitenliste.get(j).setVisible(false);//macht alle knöpfe unsichtbar
        }
        for (int i=0; i<anzVars; i++) {
            buttons.get(i).setVisible(true);
            labels.get(i).setVisible(true);
            textFields.get(i).setVisible(true);
            einheitenliste.get(i).setVisible(true);//macht so viele wieder sichtbar wie anzahl der Variablen
        }
        System.out.println(Arrays.toString(initDefault2));
        for (int k=0; k<anzVars; k++) {
            if (Character.toString(initDefault2[k].charAt(1)).matches("[1-9]")) {
                buttons.get(k).setText(Character.toString(initDefault2[k].charAt(0))+Character.toString(initDefault2[k].charAt(1)));
            }
            else {
                buttons.get(k).setText(Character.toString(initDefault2[k].charAt(0)));}

            einheitenliste.get(k).setText(einheit.getEinheitByFormelzeichen(Character.toString(buttons.get(k).getText().charAt(0)))[0][1]);

            String[] tempS = einheit.getEinheitByFormelzeichen(Character.toString(buttons.get(k).getText().charAt(0)))[1];

            int AnzEinheiten = tempS.length;
            labels.get(k).removeAllItems();
            for (int j=0; j<AnzEinheiten; j++) {
                labels.get(k).addItem(tempS[j]);
                System.out.println(tempS[j]);
            }//lädt die label neu

        }

        formelVorS.setText(info.getFormulasByIndex(comboBox.getSelectedIndex())[0]);
    }



    private void createUIComponents() {
        // TODO: place custom component creation code here
    }

    public static void main(String[] args) {
        new MainWindow();//startet programm
    }


}
