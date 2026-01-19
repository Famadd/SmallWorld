package vuecontroleur;

import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.*;

public class EcranAccueil extends JDialog {

    public enum Mode { LOCAL }
    private Mode modeSelectionne;

    public EcranAccueil(JFrame parent, int width, int height) {
        super(parent, "Bienvenue sur Smallworld", true);

        setSize(width, height);
        setLocationRelativeTo(parent);
        setLayout(null);

        JLabel background = new JLabel();
        background.setBounds(0, 0, width, height);
        ImageIcon bgIcon = new ImageIcon("./data/fond/fondecran.png");
        background.setIcon(new ImageIcon(bgIcon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH)));
        add(background);

        JButton btnLocal = new JButton("Jouer");
        btnLocal.setBounds(width/2-(width/8), height/2 + 80, width/4, 50);
        btnLocal.setFont(new Font("Arial", Font.BOLD, 18));
        background.add(btnLocal);

        btnLocal.addActionListener((ActionEvent e) -> {
            modeSelectionne = Mode.LOCAL;
            dispose();
        });
    }

    public Mode getModeSelectionne() {
        return modeSelectionne;
    }
}
