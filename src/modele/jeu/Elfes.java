package modele.jeu;

import modele.plateau.Plateau;

public class Elfes extends Unites {
    
    private int atteinte;

    public Elfes(Plateau _plateau) {
        super(_plateau);
        biomeFav = new Foret();
        pointMouvement = 2;
        attaque = 4;
        defense = 3;
        atteinte = 2;
    }

    public int getAtteinte(){
        return atteinte;
    }
}
