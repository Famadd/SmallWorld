import javax.swing.*;
import modele.jeu.Jeu;
import vuecontroleur.EcranAccueil;
import vuecontroleur.EcranLocal;
import vuecontroleur.VueControleur;

public class Main {
    public static void main(String[] args) {

        Runnable r = new Runnable() {
            @Override
            public void run() {

                JFrame parent = new JFrame();
                parent.setUndecorated(true);
                parent.setSize(800, 600);
                parent.setLocationRelativeTo(null);
                parent.setVisible(true);

                EcranAccueil menu = new EcranAccueil(parent, parent.getWidth(), parent.getHeight());
                menu.setVisible(true);

                EcranAccueil.Mode mode = menu.getModeSelectionne();

                parent.dispose();

                if(mode == EcranAccueil.Mode.LOCAL) {
                    EcranLocal ecranLocal = new EcranLocal(parent, parent.getWidth(), parent.getHeight());
                    ecranLocal.setVisible(true);

                    int nbJ = ecranLocal.getNbJoueurs();
                    int nbT = ecranLocal.getNbTours();
                    Jeu jeu = new Jeu(nbJ, nbT, ecranLocal.getNomsJoueurs());

                    VueControleur vc = new VueControleur(parent, jeu);
                    vc.setVisible(true);
                }
            }
        };
        SwingUtilities.invokeLater(r);
    }
}
