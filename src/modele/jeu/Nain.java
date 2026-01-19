package modele.jeu;

import modele.plateau.Plateau;

public class Nain extends Unites {

    private boolean invulnerabilite;

    public Nain(Plateau _plateau) {
        super(_plateau);
        biomeFav = new Montagne();
        pointMouvement = 1;
        attaque = 2;
        defense = 5;   
        invulnerabilite = true; 
    }
    
    public void setInvul(boolean _invulnerabilite){
        invulnerabilite = _invulnerabilite;
    }

    public boolean getInvul(){
        return invulnerabilite;
    }
}