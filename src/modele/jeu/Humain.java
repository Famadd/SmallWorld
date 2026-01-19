package modele.jeu;

import modele.plateau.Case;
import modele.plateau.Plateau;

public class Humain extends Unites {
    public Humain(Plateau _plateau) {
        super(_plateau);
        biomeFav = new Plaine();
        pointMouvement = 2;
        attaque = 5;
        defense = 4;  
    }

    public void changementBiome(Case case2){
        if(case2.getBiomes().getClass().equals(this.biomeFav.getClass()))
        {
            for(Case voisin : case2.getAdjacentCases()){
                voisin.setBiome(biomeFav);
            }
        }
    }

}
