import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Arrays;
import com.intellij.uiDesigner.core.*;
//benötigte Bibliotheken importiert

public class MainWindow extends JFrame {

    //speichern der einzelnen Felder für variablen in Listen
    ArrayList<JRadioButton> buttons = new ArrayList<JRadioButton>();
    ArrayList<JComboBox> labels = new ArrayList<JComboBox>();
    ArrayList<JTextField> textFields = new ArrayList<JTextField>();
    ArrayList<JLabel> einheitenliste =  new ArrayList<JLabel>();


    Information info;
    Einheiten einheit;

    public MainWindow() {
        initComponents();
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
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        }
        catch (Exception e) {
            System.err.println("Couldn't load look and feel");
        }
        new MainWindow();//startet programm
    }



    private void initComponents() {
        // JFormDesigner - Component initialization - DO NOT MODIFY  //GEN-BEGIN:initComponents  @formatter:off
        // Generated using JFormDesigner Evaluation license - unknown
        panel1ain = new JPanel();
        nameberschrift = new JLabel();
        buttonLabel = new JPanel();
        radioButton1 = new JRadioButton();
        radioButton2 = new JRadioButton();
        radioButton3 = new JRadioButton();
        radioButton4 = new JRadioButton();
        radioButton5 = new JRadioButton();
        FormelzeichenLabel = new JPanel();
        l5 = new JComboBox();
        l1 = new JComboBox<>();
        l2 = new JComboBox();
        l4 = new JComboBox();
        l3 = new JComboBox<>();
        einheit1 = new JLabel();
        einheit2 = new JLabel();
        einheit3 = new JLabel();
        einheit4 = new JLabel();
        einheit5 = new JLabel();
        TextFeldLabel = new JPanel();
        textField1 = new JTextField();
        textField2 = new JTextField();
        textField3 = new JTextField();
        textField4 = new JTextField();
        textField5 = new JTextField();
        comboBox = new JComboBox<>();
        calcButton = new JButton();
        solutionLabel = new JLabel();
        solution = new JLabel();
        button1 = new JButton();
        var vSpacer1 = new Spacer();
        formelVorS = new JLabel();
        infoTextButton = new JButton();
        ergebnusFormel = new JLabel();
        var hSpacer1 = new Spacer();

        //======== panel1ain ========
        {
            panel1ain.setBorder (new javax. swing. border. CompoundBorder( new javax .swing .border .TitledBorder (new javax
            . swing. border. EmptyBorder( 0, 0, 0, 0) , "JFor\u006dDesi\u0067ner \u0045valu\u0061tion", javax. swing
            . border. TitledBorder. CENTER, javax. swing. border. TitledBorder. BOTTOM, new java .awt .
            Font ("Dia\u006cog" ,java .awt .Font .BOLD ,12 ), java. awt. Color. red
            ) ,panel1ain. getBorder( )) ); panel1ain. addPropertyChangeListener (new java. beans. PropertyChangeListener( ){ @Override
            public void propertyChange (java .beans .PropertyChangeEvent e) {if ("bord\u0065r" .equals (e .getPropertyName (
            ) )) throw new RuntimeException( ); }} );
            panel1ain.setLayout(new GridLayoutManager(7, 8, new Insets(0, 0, 0, 0), -1, -1));

            //---- nameberschrift ----
            nameberschrift.setText("elektrotechnischer Formelrechner");
            panel1ain.add(nameberschrift, new GridConstraints(0, 1, 1, 4,
                GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                GridConstraints.SIZEPOLICY_FIXED,
                GridConstraints.SIZEPOLICY_FIXED,
                null, null, null));

            //======== buttonLabel ========
            {
                buttonLabel.setEnabled(false);
                buttonLabel.setLayout(new GridLayoutManager(5, 1, new Insets(0, 0, 0, 0), -1, -1));

                //---- radioButton1 ----
                radioButton1.setText("RadioButton");
                buttonLabel.add(radioButton1, new GridConstraints(0, 0, 1, 1,
                    GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                    GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                    GridConstraints.SIZEPOLICY_FIXED,
                    null, null, null));

                //---- radioButton2 ----
                radioButton2.setText("RadioButton");
                buttonLabel.add(radioButton2, new GridConstraints(1, 0, 1, 1,
                    GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                    GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                    GridConstraints.SIZEPOLICY_FIXED,
                    null, null, null));

                //---- radioButton3 ----
                radioButton3.setText("RadioButton");
                buttonLabel.add(radioButton3, new GridConstraints(2, 0, 1, 1,
                    GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                    GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                    GridConstraints.SIZEPOLICY_FIXED,
                    null, null, null));

                //---- radioButton4 ----
                radioButton4.setText("RadioButton");
                buttonLabel.add(radioButton4, new GridConstraints(3, 0, 1, 1,
                    GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                    GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                    GridConstraints.SIZEPOLICY_FIXED,
                    null, null, null));

                //---- radioButton5 ----
                radioButton5.setText("RadioButton");
                buttonLabel.add(radioButton5, new GridConstraints(4, 0, 1, 1,
                    GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                    GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                    GridConstraints.SIZEPOLICY_FIXED,
                    null, null, null));
            }
            panel1ain.add(buttonLabel, new GridConstraints(1, 1, 1, 2,
                GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH,
                GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                null, null, null));

            //======== FormelzeichenLabel ========
            {
                FormelzeichenLabel.setLayout(new GridLayoutManager(5, 2, new Insets(0, 0, 0, 0), -1, -1));
                FormelzeichenLabel.add(l5, new GridConstraints(4, 0, 1, 1,
                    GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                    GridConstraints.SIZEPOLICY_CAN_GROW,
                    GridConstraints.SIZEPOLICY_FIXED,
                    null, null, null));

                //---- l1 ----
                l1.setModel(new DefaultComboBoxModel<>(new String[] {

                }));
                FormelzeichenLabel.add(l1, new GridConstraints(0, 0, 1, 1,
                    GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                    GridConstraints.SIZEPOLICY_CAN_GROW,
                    GridConstraints.SIZEPOLICY_FIXED,
                    null, null, null));
                FormelzeichenLabel.add(l2, new GridConstraints(1, 0, 1, 1,
                    GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                    GridConstraints.SIZEPOLICY_CAN_GROW,
                    GridConstraints.SIZEPOLICY_FIXED,
                    null, null, null));
                FormelzeichenLabel.add(l4, new GridConstraints(3, 0, 1, 1,
                    GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                    GridConstraints.SIZEPOLICY_CAN_GROW,
                    GridConstraints.SIZEPOLICY_FIXED,
                    null, null, null));

                //---- l3 ----
                l3.setModel(new DefaultComboBoxModel<>(new String[] {

                }));
                FormelzeichenLabel.add(l3, new GridConstraints(2, 0, 1, 1,
                    GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                    GridConstraints.SIZEPOLICY_CAN_GROW,
                    GridConstraints.SIZEPOLICY_FIXED,
                    null, null, null));

                //---- einheit1 ----
                einheit1.setText("Label");
                FormelzeichenLabel.add(einheit1, new GridConstraints(0, 1, 1, 1,
                    GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                    GridConstraints.SIZEPOLICY_FIXED,
                    GridConstraints.SIZEPOLICY_FIXED,
                    null, null, null));

                //---- einheit2 ----
                einheit2.setText("Label");
                FormelzeichenLabel.add(einheit2, new GridConstraints(1, 1, 1, 1,
                    GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                    GridConstraints.SIZEPOLICY_FIXED,
                    GridConstraints.SIZEPOLICY_FIXED,
                    null, null, null));

                //---- einheit3 ----
                einheit3.setText("Label");
                FormelzeichenLabel.add(einheit3, new GridConstraints(2, 1, 1, 1,
                    GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                    GridConstraints.SIZEPOLICY_FIXED,
                    GridConstraints.SIZEPOLICY_FIXED,
                    null, null, null));

                //---- einheit4 ----
                einheit4.setText("Label");
                FormelzeichenLabel.add(einheit4, new GridConstraints(3, 1, 1, 1,
                    GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                    GridConstraints.SIZEPOLICY_FIXED,
                    GridConstraints.SIZEPOLICY_FIXED,
                    null, null, null));

                //---- einheit5 ----
                einheit5.setText("Label");
                FormelzeichenLabel.add(einheit5, new GridConstraints(4, 1, 1, 1,
                    GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                    GridConstraints.SIZEPOLICY_FIXED,
                    GridConstraints.SIZEPOLICY_FIXED,
                    null, null, null));
            }
            panel1ain.add(FormelzeichenLabel, new GridConstraints(1, 5, 1, 1,
                GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH,
                GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                null, null, null));

            //======== TextFeldLabel ========
            {
                TextFeldLabel.setLayout(new GridLayoutManager(5, 1, new Insets(0, 0, 0, 0), -1, -1));

                //---- textField1 ----
                textField1.setText("3");
                TextFeldLabel.add(textField1, new GridConstraints(0, 0, 1, 1,
                    GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                    GridConstraints.SIZEPOLICY_CAN_GROW | GridConstraints.SIZEPOLICY_WANT_GROW,
                    GridConstraints.SIZEPOLICY_FIXED,
                    null, null, null));

                //---- textField2 ----
                textField2.setText("5");
                TextFeldLabel.add(textField2, new GridConstraints(1, 0, 1, 1,
                    GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                    GridConstraints.SIZEPOLICY_CAN_GROW | GridConstraints.SIZEPOLICY_WANT_GROW,
                    GridConstraints.SIZEPOLICY_FIXED,
                    null, null, null));

                //---- textField3 ----
                textField3.setText("7");
                TextFeldLabel.add(textField3, new GridConstraints(2, 0, 1, 1,
                    GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                    GridConstraints.SIZEPOLICY_CAN_GROW | GridConstraints.SIZEPOLICY_WANT_GROW,
                    GridConstraints.SIZEPOLICY_FIXED,
                    null, null, null));

                //---- textField4 ----
                textField4.setText("6");
                TextFeldLabel.add(textField4, new GridConstraints(3, 0, 1, 1,
                    GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                    GridConstraints.SIZEPOLICY_CAN_GROW | GridConstraints.SIZEPOLICY_WANT_GROW,
                    GridConstraints.SIZEPOLICY_FIXED,
                    null, null, null));

                //---- textField5 ----
                textField5.setText("4");
                TextFeldLabel.add(textField5, new GridConstraints(4, 0, 1, 1,
                    GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                    GridConstraints.SIZEPOLICY_CAN_GROW | GridConstraints.SIZEPOLICY_WANT_GROW,
                    GridConstraints.SIZEPOLICY_FIXED,
                    null, null, null));
            }
            panel1ain.add(TextFeldLabel, new GridConstraints(1, 6, 1, 1,
                GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH,
                GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                null, null, null));

            //---- comboBox ----
            comboBox.setModel(new DefaultComboBoxModel<>(new String[] {

            }));
            panel1ain.add(comboBox, new GridConstraints(1, 0, 2, 1,
                GridConstraints.ANCHOR_WEST, GridConstraints.FILL_HORIZONTAL,
                GridConstraints.SIZEPOLICY_CAN_GROW,
                GridConstraints.SIZEPOLICY_FIXED,
                null, null, null));

            //---- calcButton ----
            calcButton.setText("Aktualisieren");
            panel1ain.add(calcButton, new GridConstraints(4, 0, 1, 1,
                GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                GridConstraints.SIZEPOLICY_FIXED,
                null, null, null));

            //---- solutionLabel ----
            solutionLabel.setText("L\u00f6sung:");
            panel1ain.add(solutionLabel, new GridConstraints(3, 5, 1, 1,
                GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                GridConstraints.SIZEPOLICY_FIXED,
                GridConstraints.SIZEPOLICY_FIXED,
                null, null, null));

            //---- solution ----
            solution.setText("");
            panel1ain.add(solution, new GridConstraints(3, 6, 1, 1,
                GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                GridConstraints.SIZEPOLICY_FIXED,
                GridConstraints.SIZEPOLICY_FIXED,
                null, null, null));

            //---- button1 ----
            button1.setText("Ausrechnen");
            panel1ain.add(button1, new GridConstraints(6, 6, 1, 1,
                GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                GridConstraints.SIZEPOLICY_FIXED,
                null, null, null));
            panel1ain.add(vSpacer1, new GridConstraints(5, 5, 1, 1,
                GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_VERTICAL,
                GridConstraints.SIZEPOLICY_CAN_SHRINK,
                GridConstraints.SIZEPOLICY_CAN_GROW | GridConstraints.SIZEPOLICY_WANT_GROW,
                null, null, null));

            //---- formelVorS ----
            formelVorS.setText("F");
            panel1ain.add(formelVorS, new GridConstraints(3, 1, 1, 1,
                GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                GridConstraints.SIZEPOLICY_FIXED,
                GridConstraints.SIZEPOLICY_FIXED,
                null, null, null));

            //---- infoTextButton ----
            infoTextButton.setText("Infotext");
            panel1ain.add(infoTextButton, new GridConstraints(6, 0, 1, 1,
                GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW,
                GridConstraints.SIZEPOLICY_FIXED,
                null, null, null));

            //---- ergebnusFormel ----
            ergebnusFormel.setText("ergebniss");
            panel1ain.add(ergebnusFormel, new GridConstraints(3, 3, 1, 1,
                GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE,
                GridConstraints.SIZEPOLICY_FIXED,
                GridConstraints.SIZEPOLICY_FIXED,
                null, null, null));
            panel1ain.add(hSpacer1, new GridConstraints(1, 7, 1, 1,
                GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL,
                GridConstraints.SIZEPOLICY_CAN_GROW | GridConstraints.SIZEPOLICY_WANT_GROW,
                GridConstraints.SIZEPOLICY_CAN_SHRINK,
                null, null, null));
        }
        // JFormDesigner - End of component initialization  //GEN-END:initComponents  @formatter:on
    }

    // JFormDesigner - Variables declaration - DO NOT MODIFY  //GEN-BEGIN:variables  @formatter:off
    // Generated using JFormDesigner Evaluation license - unknown
    private JPanel panel1ain;
    private JLabel nameberschrift;
    private JPanel buttonLabel;
    private JRadioButton radioButton1;
    private JRadioButton radioButton2;
    private JRadioButton radioButton3;
    private JRadioButton radioButton4;
    private JRadioButton radioButton5;
    private JPanel FormelzeichenLabel;
    private JComboBox l5;
    private JComboBox<String> l1;
    private JComboBox l2;
    private JComboBox l4;
    private JComboBox<String> l3;
    private JLabel einheit1;
    private JLabel einheit2;
    private JLabel einheit3;
    private JLabel einheit4;
    private JLabel einheit5;
    private JPanel TextFeldLabel;
    private JTextField textField1;
    private JTextField textField2;
    private JTextField textField3;
    private JTextField textField4;
    private JTextField textField5;
    private JComboBox<String> comboBox;
    private JButton calcButton;
    private JLabel solutionLabel;
    private JLabel solution;
    private JButton button1;
    private JLabel formelVorS;
    private JButton infoTextButton;
    private JLabel ergebnusFormel;
    // JFormDesigner - End of variables declaration  //GEN-END:variables  @formatter:on
}
