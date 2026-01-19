package modele.jeu;

import java.util.ArrayList;


public class Joueur {

    private Jeu jeu;
    private ArrayList<Unites> unites;
    private boolean passerTour;
    private int score;
    private String nom;

    public Joueur(Jeu _jeu) {
        jeu = _jeu;
        score = 0;
        unites = new ArrayList<>() ;
        unites.add(new Elfes(_jeu.getPlateau()));
        unites.add(new Elfes(_jeu.getPlateau()));
        unites.add(new Humain(_jeu.getPlateau()));
        unites.add(new Humain(_jeu.getPlateau()));
        unites.add(new Nain(_jeu.getPlateau()));
        unites.add(new Nain(_jeu.getPlateau()));
        unites.add(new Gobelin(_jeu.getPlateau()));
        unites.add(new Gobelin(_jeu.getPlateau()));

    }
    public ArrayList<Unites> getUnites(){
        return unites;
    }
    public boolean getPasseTour(){
        return passerTour;
    }

    public void setPasserTour(){
        passerTour = !passerTour;
    }

    public boolean finish(){
        for(Unites unite : unites){
            if(unite.getaBougee() == false) return false;
            System.out.println("UNITE : " + unite.getaBougee());
        }
        calculScore();
        System.out.println("score : " + score);
        return true;
    }

    public int getNbUnites(){
        return unites.size();
    }

    public Coup getCoup() {

        synchronized (jeu) {
            try {
                jeu.wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        return jeu.coupRecu;
    }

    public int getScore(){
        return score;
    }
    public void setScore(){
        score++;
    }

    public void calculScore(){
        for(Unites unite: unites){
            if(unite.c.getBiomes().getClass().isInstance(unite.getBiomeFav())){
                score++;
            }
        }
    }

    public Jeu getJeu(){
        return jeu;
    }

    public String getNom(){
        return nom;
    }

    public void setNom(String _nom){
        nom = _nom;
    }

}
