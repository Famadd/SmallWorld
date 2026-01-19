package modele.jeu;
import modele.plateau.Plateau;
import modele.plateau.Case;


public abstract class Biomes {
    
    protected int compteurDeCase;
    protected boolean obstacle;

    public Biomes(){
        compteurDeCase = 0;
        obstacle = false;
    }

    public void incrementCompteur(){
        compteurDeCase++;
    }

    public int getCompteur(){
        return compteurDeCase;
    }

    public boolean getObstacle(){
        return obstacle;
    }

    public void setObstacle(boolean _obstacle){
        obstacle = _obstacle;
    }

}
