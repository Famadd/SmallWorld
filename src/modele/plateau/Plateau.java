/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modele.plateau;


import modele.jeu.*;


import java.awt.Point;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Observable;
import java.util.Random;

public abstract class Plateau extends Observable {

    public int SIZE_X;
    public int SIZE_Y;


    protected HashMap<Case, Point> map = new  HashMap<Case, Point>(); // permet de récupérer la position d'une case à partir de sa référence
    protected Case[][] grilleCases; // permet de récupérer une case à partir de ses coordonnées

    public Plateau(int _SIZE_X,int _SIZE_Y) {
        SIZE_X = _SIZE_X;
        SIZE_Y = _SIZE_Y;
        
        grilleCases = new Case[SIZE_X][SIZE_Y];

        initPlateauVide();
    }

    public Case[][] getCases() {
        return grilleCases;
    }

    private void initPlateauVide() {

        for (int x = 0; x < SIZE_X; x++) {
            for (int y = 0; y < SIZE_Y; y++) {
                grilleCases[x][y] = new Case(this);
                grilleCases[x][y].setRowCol(x,y);
                map.put(grilleCases[x][y], new Point(x, y));
            }

        }

    }

    public abstract void initialiser();

    public void arriverCase(Case c, Unites u) {

        c.u.add(u);

    }

    public void deplacerUnite(Case c1, Case c2) {
        if (c1.u != null) {

            c1.u.get(c1.u.size() - 1).allerSurCase(c2);

        }

        setChanged();
        notifyObservers();

    }


    /** Indique si p est contenu dans la grille
     */
    private boolean contenuDansGrille(Point p) {
        return p.x >= 0 && p.x < SIZE_X && p.y >= 0 && p.y < SIZE_Y;
    }
    
    private Case caseALaPosition(Point p) {
        Case retour = null;
        
        if (contenuDansGrille(p)) {
            retour = grilleCases[p.x][p.y];
        }
        return retour;
    }


}
