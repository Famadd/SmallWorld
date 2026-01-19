package vuecontroleur;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Observable;
import java.util.Observer;
import javax.swing.*;

import modele.jeu.Unites;
import modele.jeu.Elfes;
import modele.jeu.Humain;
import modele.jeu.Gobelin;
import modele.jeu.Nain;

import modele.jeu.Coup;
import modele.jeu.Jeu;

import modele.jeu.Biomes;
import modele.jeu.Plaine;
import modele.jeu.Montagne;
import modele.jeu.Desert;
import modele.jeu.Foret;
import modele.jeu.BiomesSpe;


import modele.plateau.Case;
import modele.plateau.Plateau;


/** Cette classe a deux fonctions :
 *  (1) Vue : proposer une représentation graphique de l'application (cases graphiques, etc.)
 *  (2) Controleur : écouter les évènements clavier et déclencher le traitement adapté sur le modèle (clic position départ -> position arrivée pièce))
 *
 */
public class VueControleur extends JFrame implements Observer {
    private Plateau plateau; // référence sur une classe de modèle : permet d'accéder aux données du modèle pour le rafraichissement, permet de communiquer les actions clavier (ou souris)
    private Jeu jeu;
    private final int sizeX; // taille de la grille affichée
    private final int sizeY;
    private static final int pxCase = 100; // nombre de pixel par case
    // icones affichées dans la grille

    private Image icoCAcc;
    private Image icoCAtt;

    private Image icoElfesJ1;
    private Image icoHumainJ1;
    private Image icoGobelinJ1;
    private Image icoNainJ1;

    private Image icoElfesJ2;
    private Image icoHumainJ2;
    private Image icoGobelinJ2;
    private Image icoNainJ2;

    private Image icoElfesJ3;
    private Image icoHumainJ3;
    private Image icoGobelinJ3;
    private Image icoNainJ3;

    private Image icoElfesJ4;
    private Image icoHumainJ4;
    private Image icoGobelinJ4;
    private Image icoNainJ4;

    private Image icoDesert;
    private Image icoMontagne;
    private Image icoPlaine;
    private Image icoForet;

    private Image icoDesertObstacle;
    private Image icoMontagneObstacle;
    private Image icoPlaineObstacle;
    private Image icoForetObstacle;
    
    private Unites uniteSelectionnee = null;

    private JComponent grilleIP;
    private Case caseClic1; // mémorisation des cases cliquées
    private Case caseClic2;
    private boolean attenteAffichageAttaque;
    private boolean gobelinDepl;
    private int distanceAtt;


    private ImagePanel[][] tabIP; // cases graphique (au moment du rafraichissement, chaque case va être associée à une icône background et front, suivant ce qui est présent dans le modèle)


    public VueControleur(JFrame parent, Jeu _jeu) {

        setSize(parent.getWidth(), parent.getHeight());
        setLocationRelativeTo(parent);
        
        jeu = _jeu;
        plateau = jeu.getPlateau();
        sizeX = plateau.SIZE_X;
        sizeY = plateau.SIZE_Y;
        attenteAffichageAttaque = false;
        gobelinDepl = false;
        distanceAtt = 0;
        

        chargerLesIcones();
        placerLesComposantsGraphiques();

        plateau.addObserver(this);

        mettreAJourAffichage();

    }


    private void chargerLesIcones() {
        //icoElfes = new ImageIcon("./data/res/cat.png").getImage();
        //icoDesert = new ImageIcon("./data/res/desert.png").getImage();

        icoCAcc = new ImageIcon("./data/terrain/caseacc.png").getImage();
        icoCAtt = new ImageIcon("./data/terrain/caseatt.png").getImage();


        icoElfesJ1 = new ImageIcon("./data/units/elfeRouge.png").getImage();
        icoHumainJ1 = new ImageIcon("./data/units/humainRouge.png").getImage();
        icoGobelinJ1 = new ImageIcon("./data/units/gobelinRouge.png").getImage();
        icoNainJ1 = new ImageIcon("./data/units/nainRouge.png").getImage();

        icoElfesJ2 = new ImageIcon("./data/units/elfeBleu.png").getImage();
        icoHumainJ2 = new ImageIcon("./data/units/humainBleu.png").getImage();
        icoGobelinJ2 = new ImageIcon("./data/units/gobelinBleu.png").getImage();
        icoNainJ2 = new ImageIcon("./data/units/nainBleu.png").getImage();
        
        icoElfesJ3 = new ImageIcon("./data/units/elfeJaune.png").getImage();
        icoHumainJ3 = new ImageIcon("./data/units/humainJaune.png").getImage();
        icoGobelinJ3 = new ImageIcon("./data/units/gobelinJaune.png").getImage();
        icoNainJ3 = new ImageIcon("./data/units/gobelinJaune.png").getImage();

        icoElfesJ4 = new ImageIcon("./data/units/elfeVert.png").getImage();
        icoHumainJ4 = new ImageIcon("./data/units/humainVert.png").getImage();
        icoGobelinJ4 = new ImageIcon("./data/units/gobelinVert.png").getImage();
        icoNainJ4 = new ImageIcon("./data/units/gobelinVert.png").getImage();

        icoDesert = new ImageIcon("./data/terrain/desert.png").getImage();
        icoMontagne = new ImageIcon("./data/terrain/mountain.png").getImage();
        icoPlaine = new ImageIcon("./data/terrain/plain.png").getImage();
        icoForet = new ImageIcon("./data/terrain/forest.png").getImage();

        icoDesertObstacle = new ImageIcon("./data/terrain/obstacleDesert.png").getImage();
        icoMontagneObstacle = new ImageIcon("./data/terrain/obstacleMontagne.png").getImage();
        icoPlaineObstacle = new ImageIcon("./data/terrain/obstaclePlaine.png").getImage();
        icoForetObstacle = new ImageIcon("./data/terrain/obstacleForet.png").getImage();

    }

    private JPanel creerMenu(){
        JPanel menu = new JPanel();
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));

        menu.setPreferredSize(new Dimension(130, getHeight())); // largeur du menu

        JButton boutonFinTour = new JButton("Passer son tour");
        JButton boutonAnnulerAction = new JButton("Annuler l'action");
        JButton boutonQuitter = new JButton("Quitter");

        boutonFinTour.addActionListener(e -> {
            if(caseClic1 == null){
                jeu.getJoueurCourant().calculScore();
                System.out.println("score : " + jeu.getJoueurCourant().getScore());
                jeu.tour();

            } else {
                System.out.println("Vous devez finir votre action !");
            }

        });

        boutonAnnulerAction.addActionListener(e -> {
            if(caseClic1 != null){
                if(caseClic1.getUnites().get(caseClic1.getUnites().size() - 1).getaBougee() && !caseClic1.getUnites().get(caseClic1.getUnites().size() - 1).getaAttaquee()){
                    System.out.println("Vous devez attaquer !");
                }
                else {
                    caseClic1 = null;
                    mettreAJourAffichage();
                }
            }
        });

        boutonQuitter.addActionListener(e -> {
            System.exit(0);
        });

        menu.add(Box.createVerticalStrut(250));
        menu.add(boutonFinTour);
        menu.add(Box.createVerticalStrut(20)); // espace
        menu.add(boutonAnnulerAction);
        menu.add(Box.createVerticalStrut(20));
        menu.add(boutonQuitter);

    return menu;
    }


    private void placerLesComposantsGraphiques() {
        setTitle("Smallworld");
        setResizable(true);
        setSize(sizeX * pxCase + 250, sizeY * pxCase + 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // permet de terminer l'application à la fermeture de la fenêtre

        setLayout(new BorderLayout());

        JPanel panelMenu = creerMenu();
        add(panelMenu, BorderLayout.EAST);

        grilleIP = new JPanel(new GridLayout(sizeY, sizeX)); // grilleJLabels va contenir les cases graphiques et les positionner sous la forme d'une grille

        tabIP = new ImagePanel[sizeX][sizeY];

        for (int y = 0; y < sizeY; y++) {
            for (int x = 0; x < sizeX; x++) {
                ImagePanel iP = new ImagePanel();

                tabIP[x][y] = iP; // on conserve les cases graphiques dans tabJLabel pour avoir un accès pratique à celles-ci (voir mettreAJourAffichage() )

                final int xx = x; // permet de compiler la classe anonyme ci-dessous
                final int yy = y;
                // écouteur de clics
                iP.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {

                        handleClicks(xx,yy);

                    }
                });



                grilleIP.add(iP);
            }
        }
        add(grilleIP, BorderLayout.CENTER );
        setVisible(true);
    }

    
    /**
     * Il y a une grille du côté du modèle ( jeu.getGrille() ) et une grille du côté de la vue (tabIP)
     */
    private void mettreAJourAffichage() {


        for (int x = 0; x < sizeX; x++) {
            for (int y = 0; y < sizeY; y++) {
                if(!gobelinDepl){
                    tabIP[x][y].setCaseAcc(null);
                }
                tabIP[x][y].setCaseAtt(null);
                // biome par défault, à adapter suivant le modèle
                Biomes biome = jeu.getPlateau().getCases()[x][y].getBiomes();
                if(biome instanceof Plaine){
                    tabIP[x][y].setBackground(icoPlaine);
                    if(biome.getObstacle()){
                        tabIP[x][y].setObstacle(icoPlaineObstacle);
                    }
                }
                else if(biome instanceof Desert){
                    tabIP[x][y].setBackground(icoDesert);
                    if(biome.getObstacle()){
                        tabIP[x][y].setObstacle(icoDesertObstacle);
                    }
                }
                else if(biome instanceof Montagne){
                    tabIP[x][y].setBackground(icoMontagne);
                    if(biome.getObstacle()){
                        tabIP[x][y].setObstacle(icoMontagneObstacle);
                    }
                }
                else if(biome instanceof Foret){
                    tabIP[x][y].setBackground(icoForet);
                    if(biome.getObstacle()){
                        tabIP[x][y].setObstacle(icoForetObstacle);
                    }
                }

                ArrayList <Unites> uniteCase = jeu.getPlateau().getCases()[x][y].getUnites();

                if(!(uniteCase.isEmpty())){
                    if(uniteCase.get(0) instanceof Humain){
                        if(jeu.getJoueur1() == uniteCase.get(0).getJoueur()){
                            tabIP[x][y].setFront(icoHumainJ1);
                        }
                        else if(jeu.getJoueur2() == uniteCase.get(0).getJoueur()) {
                            tabIP[x][y].setFront(icoHumainJ2);
                        }
                        else if(jeu.getJoueur3() == uniteCase.get(0).getJoueur()) {
                            tabIP[x][y].setFront(icoHumainJ3);
                        }
                        else if(jeu.getJoueur4() == uniteCase.get(0).getJoueur()) {
                            tabIP[x][y].setFront(icoHumainJ4);
                        }
                        tabIP[x][y].setTexte(jeu.getPlateau().getCases()[x][y].getNbUnites());
                        
                    }
                    else if(uniteCase.get(0) instanceof Elfes){
                        if(jeu.getJoueur1() == uniteCase.get(0).getJoueur()){
                            tabIP[x][y].setFront(icoElfesJ1);
                        }
                        else if(jeu.getJoueur2() == uniteCase.get(0).getJoueur()) {
                            tabIP[x][y].setFront(icoElfesJ2);
                        }
                        else if(jeu.getJoueur3() == uniteCase.get(0).getJoueur()) {
                            tabIP[x][y].setFront(icoElfesJ3);
                        }
                        else if(jeu.getJoueur4() == uniteCase.get(0).getJoueur()) {
                            tabIP[x][y].setFront(icoElfesJ4);
                        }
                        tabIP[x][y].setTexte(jeu.getPlateau().getCases()[x][y].getNbUnites());

                    }
                    else if(uniteCase.get(0) instanceof Gobelin){
                        if(jeu.getJoueur1() == uniteCase.get(0).getJoueur()){
                            tabIP[x][y].setFront(icoGobelinJ1);
                        }
                        else if(jeu.getJoueur2() == uniteCase.get(0).getJoueur()) {
                            tabIP[x][y].setFront(icoGobelinJ2);
                        }
                        else if(jeu.getJoueur3() == uniteCase.get(0).getJoueur()) {
                            tabIP[x][y].setFront(icoGobelinJ3);
                        }
                        else if(jeu.getJoueur4() == uniteCase.get(0).getJoueur()) {
                            tabIP[x][y].setFront(icoGobelinJ4);
                        }
                        tabIP[x][y].setTexte(jeu.getPlateau().getCases()[x][y].getNbUnites());
                    }
                    else if(uniteCase.get(0) instanceof Nain){
                        if(jeu.getJoueur1() == uniteCase.get(0).getJoueur()){
                            tabIP[x][y].setFront(icoNainJ1);
                        }
                        else if(jeu.getJoueur2() == uniteCase.get(0).getJoueur()) {
                            tabIP[x][y].setFront(icoNainJ2);
                        }
                        else if(jeu.getJoueur3() == uniteCase.get(0).getJoueur()) {
                            tabIP[x][y].setFront(icoNainJ3);
                        }
                        else if(jeu.getJoueur4() == uniteCase.get(0).getJoueur()) {
                            tabIP[x][y].setFront(icoNainJ4);
                        }
                        tabIP[x][y].setTexte(jeu.getPlateau().getCases()[x][y].getNbUnites());
                    }
                }
                else {
                    tabIP[x][y].setFront(null);
                }
            }
        }

        if (attenteAffichageAttaque && uniteSelectionnee != null) {

            if (!uniteSelectionnee.getaAttaquee() && !uniteSelectionnee.CasesAtt(uniteSelectionnee.getCase()).isEmpty()) {
                AffAtt(uniteSelectionnee);
            }

            attenteAffichageAttaque = false;
        }

        grilleIP.repaint();

    }

    // Logique des cliques sur les cases
    private void handleClicks(int x, int y){
        
        if (caseClic1 == null) {

            ArrayList<Unites> unites = plateau.getCases()[x][y].getUnites();

            if(unites.isEmpty())  return;
            Unites u = null;
            for(int i = unites.size()-1; i >=0 ;i--){
                if(!unites.get(i).getaBougee()){
                    u = unites.get(i);
                    break;
                }
            }

            uniteSelectionnee = u;

            if(uniteSelectionnee != null){
                System.out.println("CLICK 1");
                caseClic1 = plateau.getCases()[x][y];
                
                if(caseClic1.getUnites().get(0).getJoueur() == jeu.getJoueurCourant()){
                    AffDepl(uniteSelectionnee);
                    AffAtt(uniteSelectionnee);

                }
                else {
                    caseClic1 = null;
                }
            }

        } else {
            System.out.println("CLICK 2");
            caseClic2 = plateau.getCases()[x][y];
            if(!uniteSelectionnee.getaAttaquee() && !caseClic2.getUnites().isEmpty() && caseClic2.getUnites().get(caseClic2.getUnites().size() - 1).getJoueur() != uniteSelectionnee.getJoueur() && uniteSelectionnee.CasesAtt(caseClic1).contains(caseClic2)){

                if(uniteSelectionnee.calculAttaqueReussis(caseClic2)){
                    System.out.println("Attaque Réussie !");
                    uniteSelectionnee.setaAttaquee(true);
                    if(uniteSelectionnee instanceof Gobelin){
                        AffDepl(uniteSelectionnee);
                        AffAtt(uniteSelectionnee);
                        gobelinDepl = true;
                        mettreAJourAffichage();
                        return;
                    }
                } else {
                    System.out.println("Attaque Echouée !");
                    uniteSelectionnee.setaAttaquee(true);
                }
                uniteSelectionnee.setaBougee(true);
                mettreAJourAffichage();
                caseClic1 = null;
                caseClic2 = null;
                return;
            }
            if(!uniteSelectionnee.getaBougee() && uniteSelectionnee.isPossible(caseClic2)){
                jeu.envoyerCoup(new Coup(caseClic1, caseClic2), uniteSelectionnee);
                uniteSelectionnee.setaBougee(true);
                if(!uniteSelectionnee.CasesAtt(caseClic2).isEmpty() && !uniteSelectionnee.getaAttaquee()){
                    attenteAffichageAttaque = true;
                    caseClic1 = caseClic2;
                } else {
                    caseClic1 = null;
                    caseClic2 = null;
                    System.out.println("CASE CLICK 1  : 1");
                }

                return;
            }
            if(uniteSelectionnee instanceof Gobelin){
                System.out.println("Double deplacement");
                if(uniteSelectionnee.isPossible(caseClic2) && caseClic2.getUnites().isEmpty()){
                    jeu.envoyerCoup(new Coup(caseClic1, caseClic2), uniteSelectionnee);
                    ((Gobelin) uniteSelectionnee).setDoubleDeplacement(false);
                    gobelinDepl = false;
                    }
                    if(!gobelinDepl){
                        caseClic1 = null;
                    }
                caseClic2 = null;
                mettreAJourAffichage();
                return;
            }
            if(!uniteSelectionnee.CasesAtt(caseClic2).contains(caseClic2)){
                System.out.println("Vous devez attaquer !");
                return;
            }
            System.out.println("CASE CLICK 1  : 2");
            caseClic1 = null;
            caseClic2 = null;
            mettreAJourAffichage();
        }
    }
    // Affichage des déplacements possibles
    private void AffDepl(Unites u){

        if(u.getaBougee() && !(u instanceof Gobelin)) return;


        for(Case dispo : u.getCase().isPossible(u.getPM(),u)){

            tabIP[dispo.getRow()][dispo.getCol()].setCaseAcc(icoCAcc);

            }
        grilleIP.repaint();
    }
    // Affichage des attaques possibles
    private void AffAtt(Unites u){
        ArrayList<Case> caseAtt = new ArrayList<Case>();
        if(u.getaAttaquee()) return;

        if(!gobelinDepl && !u.getaAttaquee()){
            caseAtt = u.CasesAtt(u.getCase());
        }

        for(Case att : caseAtt){

            tabIP[att.getRow()][att.getCol()].setCaseAtt(icoCAtt);

        }
        grilleIP.repaint();
    }

    @Override
    public void update(Observable o, Object arg) {

        SwingUtilities.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        mettreAJourAffichage();

                    }
                }); 

    }
}
