package vuecontroleur;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import modele.jeu.Joueur;

public class EcranFin extends JFrame {

    public EcranFin(ArrayList<Joueur> joueurs) {
        setTitle("Fin de la Partie");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panel principal
        JPanel panel = new JPanel();
        panel.setBackground(new Color(245, 245, 245));
        panel.setLayout(new BorderLayout(10, 10));

        // Titre
        JLabel titre = new JLabel("Classement final", SwingConstants.CENTER);
        titre.setFont(new Font("Arial", Font.BOLD, 28));
        titre.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        panel.add(titre, BorderLayout.NORTH);

        // Panel pour le classement
        JPanel classementPanel = new JPanel();
        classementPanel.setLayout(new BoxLayout(classementPanel, BoxLayout.Y_AXIS));
        classementPanel.setBackground(new Color(245, 245, 245));
        classementPanel.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 50));

        for (Joueur j : joueurs) {
            JLabel label = new JLabel("- " + j.getNom() + " - Score : " + j.getScore());
            label.setFont(new Font("Arial", Font.PLAIN, 22));
            label.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
            classementPanel.add(label);
        }

        panel.add(classementPanel, BorderLayout.CENTER);

        // Bouton quitter
        JButton quitter = new JButton("Quitter");
        quitter.setFont(new Font("Arial", Font.PLAIN, 18));
        quitter.addActionListener(e -> System.exit(0));

        JPanel boutonPanel = new JPanel();
        boutonPanel.setBackground(new Color(245, 245, 245));
        boutonPanel.add(quitter);
        panel.add(boutonPanel, BorderLayout.SOUTH);

        add(panel);
        setVisible(true);
    }
}
