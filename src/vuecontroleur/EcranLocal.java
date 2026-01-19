package vuecontroleur;

import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class EcranLocal extends JDialog {

    private int nbJoueurs = 2;
    private int nbTours = 6;
    private ArrayList<JTextField> txtNoms;
    private JComboBox<Integer> comboJoueurs;

    public EcranLocal(JFrame parent, int width, int height) {
        super(parent, "Paramètres partie locale", true);

        setSize(width, height);
        setLocationRelativeTo(parent);
        setLayout(null);

        JLabel background = new JLabel();
        background.setBounds(0, 0, width, height);
        ImageIcon bgIcon = new ImageIcon("./data/fond/fondecran.png");
        background.setIcon(new ImageIcon(bgIcon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH)));
        background.setOpaque(true);
        add(background);
        setComponentZOrder(background, getComponentCount() - 1);


        int yStart = height / 2 + 40;
        int verticalSpacing = 25;
        int labelWidth = 160;
        int fieldWidth = 180;
        int col1X = 80;
        int col2X = 420;

        // --- Nombre de joueurs ---
        JLabel lblNbJoueurs = new JLabel("Nombre de joueurs :");
        lblNbJoueurs.setFont(new Font("Arial", Font.BOLD, 18));
        lblNbJoueurs.setBounds(width/2 - 200, yStart, labelWidth+40, 30);
        background.add(lblNbJoueurs);

        comboJoueurs = new JComboBox<>(new Integer[]{2, 3, 4});
        comboJoueurs.setBounds(width/2 , yStart, fieldWidth, 30);
        comboJoueurs.setSelectedItem(nbJoueurs);
        background.add(comboJoueurs);

        // --- Champs noms en 2 colonnes ---
        txtNoms = new ArrayList<>();

        String[] noms = {"Joueur 1", "Joueur 2", "Joueur 3", "Joueur 4"};

        for (int i = 0; i < 4; i++) {
            int colX = (i < 2) ? col1X : col2X;
            int rowY = yStart + 60 + (i % 2) * verticalSpacing;

            JLabel lbl = new JLabel(noms[i] + " :");
            lbl.setFont(new Font("Arial", Font.BOLD, 16));
            lbl.setBounds(colX, rowY, labelWidth, 30);
            background.add(lbl);

            JTextField txt = new JTextField(noms[i]);
            txt.setBounds(colX + 85, rowY, fieldWidth, 30);
            background.add(txt);

            txtNoms.add(txt);
        }

        // --- Nombre de tours sous les deux colonnes ---
        int yTours = yStart + 60 + 2*verticalSpacing + 20;

        JLabel lblNbTours = new JLabel("Nombre de tours :");
        lblNbTours.setFont(new Font("Arial", Font.BOLD, 18));
        lblNbTours.setBounds(width/2 - 200, yTours, labelWidth+40, 30);
        background.add(lblNbTours);

        JTextField txtTours = new JTextField(String.valueOf(nbTours));
        txtTours.setBounds(width/2 - 35, yTours, fieldWidth, 30);
        background.add(txtTours);

        // --- Bouton ---
        JButton btnLancer = new JButton("Lancer la partie");
        btnLancer.setFont(new Font("Arial", Font.BOLD, 18));
        btnLancer.setBounds(width/2 - 120, yTours + 70, 240, 50);
        background.add(btnLancer);


        btnLancer.addActionListener(e -> {
            nbJoueurs = (int) comboJoueurs.getSelectedItem();
            try {
                int t = Integer.parseInt(txtTours.getText());
                if(t > 0) nbTours = t;
                else { JOptionPane.showMessageDialog(this,"Le nombre de tours doit être positif !"); return; }
            } catch (NumberFormatException ex){
                JOptionPane.showMessageDialog(this,"Nombre de tours invalide !");
                return;
            }
            dispose();
        });
    }

    public int getNbJoueurs() { return nbJoueurs; }
    public int getNbTours() { return nbTours; }
    public ArrayList<String> getNomsJoueurs(){
        ArrayList<String> noms = new ArrayList<>();
        for(int i=0; i<nbJoueurs; i++){
            noms.add(txtNoms.get(i).getText());
        }
        return noms;
    }
}
