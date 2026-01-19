package modele.jeu;

import modele.plateau.Plateau;

public class Gobelin extends Unites {

    private boolean doubleDeplacement;
    
    public Gobelin(Plateau _plateau) {
        super(_plateau);
        biomeFav = new Desert();
        pointMouvement = 4;
        attaque = 3;
        defense = 2;
        doubleDeplacement = true;
    }

    public boolean peutDoubleDeplacement(){
        return doubleDeplacement && !getaAttaquee();
    }

    public void setDoubleDeplacement(boolean _doubleDeplacement){
        doubleDeplacement = _doubleDeplacement;
    }
}
