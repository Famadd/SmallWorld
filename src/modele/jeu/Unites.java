package modele.jeu;

import java.util.ArrayList;
import java.util.Random;

import modele.plateau.Case;
import modele.plateau.Plateau;
import modele.jeu.Nain;
import modele.jeu.Elfes;


/**
 * Entités amenées à bouger
 */
public abstract class Unites {

    protected Case c;
    protected Plateau plateau;
    protected int pointMouvement;
    protected Biomes biomeFav;
    private Joueur joueur;
    protected boolean aBougee;
    private boolean aAttaquee;
    protected int defense;
    protected int attaque;


    public Unites(Plateau _plateau) {
        plateau = _plateau;
        aBougee = false;
        aAttaquee = false;
    }

    public void setUniteCase(Case uCase){
        c = uCase;
    }

    public void setJoueur(Joueur player){
        joueur = player;
    }

    public Joueur getJoueur(){
        return joueur;
    }

    public int getPM(){
        return pointMouvement;
    }


    public void quitterCase() {
        c.quitterLaCase();

    }

    public boolean calculAttaqueReussis(Case caseAttaquee){
        ArrayList<Case> caseAtt = this.CasesAtt(c);
        
        if(caseAtt.contains(caseAttaquee)) {

            Unites def = caseAttaquee.getUnites().get(caseAttaquee.getUnites().size() - 1);

            int nbrDefenseurs = caseAttaquee.getNbUnites();

            float puissanceDef = def.defense + (nbrDefenseurs - 1);

            float puissanceAtt = attaque;

            if(caseAttaquee.getBiomes().getClass().equals(this.biomeFav.getClass())){
                puissanceAtt++;
            }

            float diff = puissanceAtt - puissanceDef;

            float chanceReussiteAtt = 0.5f + (diff * 0.1f);
            chanceReussiteAtt = Math.max(0.15f , Math.min(0.85f, chanceReussiteAtt));

            if(new Random().nextFloat() < chanceReussiteAtt){

                if(def instanceof Nain){
                    Nain nain = (Nain) def;
                    if(nain.getInvul()){
                        nain.setInvul(false);
                        System.out.println("Le nain avait une invulnérabilité !");
                    }
                    else{
                        def.getJoueur().getUnites().remove(def);
                        caseAttaquee.getUnites().remove(def);
                        joueur.setScore();
                    }
                }
                else{
                    def.getJoueur().getUnites().remove(def);
                    caseAttaquee.getUnites().remove(def);
                    joueur.setScore();
                }

                joueur.getJeu().nettoyerUnites();
                joueur.getJeu().verifFinPartie();

                return true;
            }
            else{
                int distanceAtt = Math.abs(c.getRow() - caseAttaquee.getRow()) + Math.abs(c.getCol() - caseAttaquee.getCol());;
                System.out.println(distanceAtt);
                if(!(this instanceof Elfes && distanceAtt == ((Elfes)this).getAtteinte() && !(def instanceof Elfes))){
                    joueur.getUnites().remove(this);
                    c.getUnites().remove(this);
                    def.getJoueur().setScore();
                }

                joueur.getJeu().nettoyerUnites();
                joueur.getJeu().verifFinPartie();
                
                return false;
            }

        }
        return false;
    }

    public boolean isPossible(Case arr){
        ArrayList<Case> casePossible = c.isPossible(this.getPM(),this);

        for(Case chemin : casePossible){
            if(arr.getRow() == chemin.getRow() && arr.getCol() == chemin.getCol()){
                return true;
            }
        }
        return false;
    } 

    public void allerSurCase(Case _c) {
        if(!(_c.getUnites().isEmpty())){
            if(_c.getUnites().get(0).getClass().isInstance(this) && _c.getUnites().get(0).getJoueur() == this.getJoueur()){
                
                quitterCase();
                c = _c;
                plateau.arriverCase(c, this);
            }
        }
        else {
            quitterCase();
            c = _c;
            plateau.arriverCase(c, this);
        }
    }

    public ArrayList<Case> CasesAtt(Case att){
        ArrayList<Case> casesAtt = new ArrayList<Case>();

        
        for(Case voisin : att.getAdjacentCases()){
            if(!voisin.getUnites().isEmpty()){
                if(voisin.getUnites().get(0).getJoueur() != this.joueur){
                    casesAtt.add(voisin);
                }
            }
            if(this instanceof Elfes){
                for(Case voisin2 : voisin.getAdjacentCases()){
                    if(!voisin2.getUnites().isEmpty()){
                        if(voisin2.getUnites().get(0).getJoueur() != this.joueur){
                            casesAtt.add(voisin2);
                        }
                    }
                }
            }
        }

        return casesAtt;
    }

    public Case getCase() {
        return c;
    }

    public boolean getaBougee() {
        return aBougee;
    }

    public void setaBougee(boolean _aBougee){
        aBougee = _aBougee;
    }

    public boolean getaAttaquee() {
        return aAttaquee;
    }

    public void setaAttaquee(boolean _aAttaquee){
        aAttaquee = _aAttaquee;
    }

    public Biomes getBiomeFav(){
        return biomeFav;
    }

}
