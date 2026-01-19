package modele.jeu;

import java.util.ArrayList;
import java.util.Random;
import modele.plateau.*;
import vuecontroleur.EcranFin;

public class Jeu extends Thread{
    private Plateau plateau;
    private ArrayList<Joueur> joueurs;
    private Joueur joueurCourant;
    protected Coup coupRecu;
    public int nbJoueur;
    private int compteur; 
    public int nbTour;
    int scoreMax;
    ArrayList <Joueur> joueurGagnant;


    public Jeu() {

        nbJoueur = 4;
        compteur = 0;
        scoreMax = 0;
        joueurGagnant = new ArrayList<>();

        
        if(nbJoueur == 2){
            plateau = new Plateau2J();
        }

        if(nbJoueur >= 3){
            plateau = new Plateau34J();
        }

        joueurs = new ArrayList<>();
        joueurs.add(new Joueur(this));
        joueurs.add(new Joueur(this));
        if(nbJoueur > 2) joueurs.add(new Joueur(this));
        if(nbJoueur > 3) joueurs.add(new Joueur(this));

        joueurCourant = joueurs.get(0);

        plateau.initialiser();
        initUnites();


        start();

    }

      public Jeu(int _nbJoueur, int _nbTour, ArrayList<String> nomsJoueurs){
        nbJoueur = _nbJoueur;
        nbTour = _nbTour;
        compteur = 0;
        scoreMax = 0;
        joueurGagnant = new ArrayList<>();


        if(nbJoueur == 2){
            plateau = new Plateau2J();
        }

        if(nbJoueur >= 3){
            plateau = new Plateau34J();
        }

        joueurs = new ArrayList<>();
        joueurs.add(new Joueur(this));
        joueurs.add(new Joueur(this));
        if(nbJoueur > 2) joueurs.add(new Joueur(this));
        if(nbJoueur > 3) joueurs.add(new Joueur(this));

        joueurCourant = joueurs.get(0);

        for(int i = 0; i < nbJoueur;i++){
            joueurs.get(i).setNom(nomsJoueurs.get(i));
        }

        plateau.initialiser();
        initUnites();


        start();
    }

    public void choisirJoueur(){

        compteur = (compteur + 1);
        joueurCourant = joueurs.get(compteur % nbJoueur);
        
    }

    public void tour() {

        choisirJoueur();

        if (joueurCourant == joueurs.get(0)) {
            nbTour--;
            System.out.println("Nouveau tour -> TOUR : " + nbTour);
        }

        if(nbTour == 0){
            calculGagnant();
        }

        for (Unites unite : joueurCourant.getUnites()) {
            unite.setaBougee(false);
            unite.setaAttaquee(false);
            if(unite instanceof Gobelin){
                ((Gobelin)unite).setDoubleDeplacement(true);
            }
        }
        
    }



    public void initUnites(){
        Random rand = new Random();

        switch (nbJoueur) {
            case 2 -> {
                ArrayList<Unites> UnitesListJ1 = joueurs.get(0).getUnites();
                ArrayList<Unites> UnitesListJ2 = joueurs.get(1).getUnites(); 

                for(int i = 0 ; i < joueurs.get(0).getNbUnites(); i++){
                    int x1,y1;
                    Case caseP;
                    do{
                        do{
                            y1=rand.nextInt(2);
                            x1=rand.nextInt(plateau.SIZE_X);
                            caseP = plateau.getCases()[x1][y1];
                        }while(caseP.getBiomes().getObstacle());

                        if(caseP.getUnites().isEmpty()){
                            break;
                        }
                    }while(!(caseP.getUnites().get(0).getClass().isInstance(UnitesListJ1.get(i))));
                    
                    caseP.getUnites().add(joueurs.get(0).getUnites().get(i));
                    joueurs.get(0).getUnites().get(i).setUniteCase(caseP);
                    for(int j = 0; j < caseP.getUnites().size(); j++)
                    {
                        caseP.getUnites().get(j).setJoueur(joueurs.get(0));
                    }
                }

                for(int i = 0 ; i < joueurs.get(1).getNbUnites(); i++){
                    int x2,y2;
                    Case caseP;
                    do{
                        do{
                            y2=rand.nextInt(2) + (plateau.SIZE_Y - 2);
                            x2=rand.nextInt(plateau.SIZE_X);
                            caseP = plateau.getCases()[x2][y2];
                        }while(caseP.getBiomes().getObstacle());

                        if(caseP.getUnites().isEmpty()){
                            break;
                        }

                    }while(!caseP.getUnites().get(0).getClass().isInstance(UnitesListJ2.get(i)));
                    
                    caseP.getUnites().add(joueurs.get(1).getUnites().get(i));
                    joueurs.get(1).getUnites().get(i).setUniteCase(caseP);
                    for(int j = 0; j < caseP.getUnites().size(); j++)
                    {
                        caseP.getUnites().get(j).setJoueur(joueurs.get(1));
                    }            
                }
            }
            case 3 -> {
                ArrayList<Unites> UnitesListJ1 = joueurs.get(0).getUnites();
                ArrayList<Unites> UnitesListJ2 = joueurs.get(1).getUnites(); 
                ArrayList<Unites> UnitesListJ3 = joueurs.get(2).getUnites(); 

                for(int i = 0 ; i < joueurs.get(0).getNbUnites(); i++){
                    int x1,y1;
                    Case caseP;
                    do{
                        do{
                            y1=rand.nextInt(3);
                            x1=rand.nextInt(3);
                            caseP = plateau.getCases()[x1][y1];
                        }while(caseP.getBiomes().getObstacle());

                        if(caseP.getUnites().isEmpty()){
                            break;
                        }
                    }while(!(caseP.getUnites().get(0).getClass().isInstance(UnitesListJ1.get(i))));
                    
                    caseP.getUnites().add(joueurs.get(0).getUnites().get(i));
                    joueurs.get(0).getUnites().get(i).setUniteCase(caseP);
                    for(int j = 0; j < caseP.getUnites().size(); j++)
                    {
                        caseP.getUnites().get(j).setJoueur(joueurs.get(0));
                    }
                }

                for(int i = 0 ; i < joueurs.get(1).getNbUnites(); i++){
                    int x2,y2;
                    Case caseP;
                    do{
                        do{
                            y2=rand.nextInt(3);
                            x2=rand.nextInt(3) + 4;
                            caseP = plateau.getCases()[x2][y2];
                        }while(caseP.getBiomes().getObstacle());

                        if(caseP.getUnites().isEmpty()){
                            break;
                        }

                    }while(!caseP.getUnites().get(0).getClass().isInstance(UnitesListJ2.get(i)));
                    
                    caseP.getUnites().add(joueurs.get(1).getUnites().get(i));
                    joueurs.get(1).getUnites().get(i).setUniteCase(caseP);
                    for(int j = 0; j < caseP.getUnites().size(); j++)
                    {
                        caseP.getUnites().get(j).setJoueur(joueurs.get(1));
                    }            
                }

                for(int i = 0 ; i < joueurs.get(2).getNbUnites(); i++){
                    int x3,y3;
                    Case caseP;
                    do{
                        do{
                            y3=rand.nextInt(3) + 4;
                            x3=rand.nextInt(3);
                            caseP = plateau.getCases()[x3][y3];

                        }while(caseP.getBiomes().getObstacle());
                                
                        if(caseP.getUnites().isEmpty()){
                                    break;
                        }

                    }while(!(caseP.getUnites().get(0).getClass().isInstance(UnitesListJ3.get(i))));
                            
                    caseP.getUnites().add(joueurs.get(2).getUnites().get(i));
                    joueurs.get(2).getUnites().get(i).setUniteCase(caseP);
                    for(int j = 0; j < caseP.getUnites().size(); j++)
                    {
                        caseP.getUnites().get(j).setJoueur(joueurs.get(2));
                    }                    
                }
            }
            case 4 -> {
                ArrayList<Unites> UnitesListJ1 = joueurs.get(0).getUnites();
                ArrayList<Unites> UnitesListJ2 = joueurs.get(1).getUnites(); 
                ArrayList<Unites> UnitesListJ3 = joueurs.get(2).getUnites(); 
                ArrayList<Unites> UnitesListJ4 = joueurs.get(3).getUnites(); 

                for(int i = 0 ; i < joueurs.get(0).getNbUnites(); i++){
                    int x1,y1;
                    Case caseP;
                    do{
                        do{
                            y1=rand.nextInt(3);
                            x1=rand.nextInt(3);
                            caseP = plateau.getCases()[x1][y1];
                        }while(caseP.getBiomes().getObstacle());

                        if(caseP.getUnites().isEmpty()){
                            break;
                        }

                    }while(!(caseP.getUnites().get(0).getClass().isInstance(UnitesListJ1.get(i))));
                    
                    caseP.getUnites().add(joueurs.get(0).getUnites().get(i));
                    joueurs.get(0).getUnites().get(i).setUniteCase(caseP);
                    for(int j = 0; j < caseP.getUnites().size(); j++)
                    {
                        caseP.getUnites().get(j).setJoueur(joueurs.get(0));
                    }
                }

                for(int i = 0 ; i < joueurs.get(1).getNbUnites(); i++){
                    int x2,y2;
                    Case caseP;
                    do{
                        do{
                            y2=rand.nextInt(3);
                            x2=rand.nextInt(3) + 4;
                            caseP = plateau.getCases()[x2][y2];
                        }while(caseP.getBiomes().getObstacle());
                        
                        if(caseP.getUnites().isEmpty()){
                            break;
                        }

                    }while(!(caseP.getUnites().get(0).getClass().isInstance(UnitesListJ2.get(i))));
                    
                    caseP.getUnites().add(joueurs.get(1).getUnites().get(i));
                    joueurs.get(1).getUnites().get(i).setUniteCase(caseP);
                    for(int j = 0; j < caseP.getUnites().size(); j++)
                    {
                        caseP.getUnites().get(j).setJoueur(joueurs.get(1));
                    }            
                }

                for(int i = 0 ; i < joueurs.get(2).getNbUnites(); i++){
                    int x3,y3 = 0;
                    Case caseP;
                    do{
                        do{
                            y3=rand.nextInt(3) + 4;
                            x3=rand.nextInt(3);
                            caseP = plateau.getCases()[x3][y3];
                        }while(caseP.getBiomes().getObstacle());
                                
                        if(caseP.getUnites().isEmpty()){
                                    break;
                        }

                    }while(!(caseP.getUnites().get(0).getClass().isInstance(UnitesListJ3.get(i))));
                            
                    caseP.getUnites().add(joueurs.get(2).getUnites().get(i));
                    joueurs.get(2).getUnites().get(i).setUniteCase(caseP);
                    for(int j = 0; j < caseP.getUnites().size(); j++)
                    {
                        caseP.getUnites().get(j).setJoueur(joueurs.get(2));
                    }                   
                }
                for(int i = 0 ; i < joueurs.get(3).getNbUnites(); i++){
                    int x4,y4 = 0;
                    Case caseP;
                    do{
                        do{
                        y4=rand.nextInt(3) + 4;
                        x4=rand.nextInt(3) + 4;
                        caseP = plateau.getCases()[x4][y4];
                        }while(caseP.getBiomes().getObstacle());
                                
                        if(caseP.getUnites().isEmpty()){
                                    break;
                        }

                    }while(!(caseP.getUnites().get(0).getClass().isInstance(UnitesListJ4.get(i))));
                            
                    caseP.getUnites().add(joueurs.get(3).getUnites().get(i));
                    joueurs.get(3).getUnites().get(i).setUniteCase(caseP);
                    for(int j = 0; j < caseP.getUnites().size(); j++)
                    {
                        caseP.getUnites().get(j).setJoueur(joueurs.get(3));
                    }                   
                }
            }
            default -> {
            }
        }
    }

    public Plateau getPlateau() {
        return plateau;
    }

    public Joueur getJoueur1(){
        return joueurs.get(0);
    }

    public Joueur getJoueur2(){
        return joueurs.get(1);
    }

    public Joueur getJoueur3(){
        return joueurs.get(2);
    }

    public Joueur getJoueur4(){
        return joueurs.get(3);
    }

    public Joueur getJoueurCourant(){
        return joueurCourant;
    }

    public ArrayList<Joueur> getJoueurs(){
        return joueurs;
    }


    public void envoyerCoup(Coup c, Unites unit) {
        coupRecu = c;

        if(unit instanceof Humain){
            ((Humain)unit).changementBiome(c.arr);
        }
        synchronized (this) {
            notify();
        }

    }


    public void appliquerCoup(Coup coup) {
        plateau.deplacerUnite(coup.dep, coup.arr);
    }

    private void calculGagnant(){
        for(Joueur joueur : joueurs){
            joueur.calculScore();
        }
        EcranFin fin = new EcranFin(joueurs);
        fin.setVisible(true);
    }

    public void nettoyerUnites(){
         for (Joueur j : joueurs) {
            for(Unites u : j.getUnites()){            
                if(u.getCase() == null){
                    j.getUnites().remove(u);
                }
            }
        }
    }

    public void verifFinPartie(){
        for (Joueur j : joueurs) {
            if (j.getUnites().isEmpty()) {
                calculGagnant();
            }
        }
    }

    public void setJoueurCourant(Joueur _joueurCourant){
        joueurCourant = _joueurCourant;
    }

    public void run() {

        jouerPartie();

        System.err.println("JEU FINI"); 
        calculGagnant();

    }

    public void jouerPartie() {

        while(true) {

            for(Joueur a : joueurs){
                if(a.getUnites().isEmpty()){
                    calculGagnant();
                }
            }
           
            Coup c = joueurCourant.getCoup();
            appliquerCoup(c);


            if (joueurCourant.finish()) {
                tour();
            }
        }
    }

}
