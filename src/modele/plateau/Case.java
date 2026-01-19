/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modele.plateau;

import modele.jeu.Unites;

import java.util.ArrayList;
import java.util.HashSet;

import modele.jeu.Biomes;

public class Case {

    protected ArrayList<Unites> u;
    protected Biomes b;
    protected int row;
    protected int col;
    protected Plateau plateau;



    public ArrayList<Case> getAdjacentCases(){
        ArrayList<Case> adj = new ArrayList<Case>();

        if(row > 0) adj.add(plateau.getCases()[row - 1][col]);
        if(row < plateau.SIZE_X - 1) adj.add(plateau.getCases()[row + 1][col]);
        if(col > 0) adj.add(plateau.getCases()[row][col - 1]);
        if(col < plateau.SIZE_Y - 1) adj.add(plateau.getCases()[row][col + 1]);

        return adj;
    }

    private void explore(Case current, int remainingPM,Unites uniteDep, HashSet<Case> visited, ArrayList<Case> result) {
        if (remainingPM < 0 || current.getBiomes().getObstacle()) return;

        if(!visited.contains(current)) visited.add(current);

        if (current != this) {
            result.add(current);
        }

        for (Case voisin : current.getAdjacentCases()) {

            if(voisin.getBiomes().getObstacle()) continue;
        
            if (voisin.getUnites().isEmpty()) {
                explore(voisin, remainingPM - 1, uniteDep, visited, result);
            }
            else {
                Unites autre = voisin.getUnites().get(0);

                if(uniteDep.getJoueur() == autre.getJoueur() && autre.getClass().equals((uniteDep.getClass()))){
                explore(voisin, remainingPM - 1, uniteDep, visited, result);
                }
            }
        }
    }


    public ArrayList<Case> isPossible(int pM,Unites uniteDep){
        ArrayList<Case> casePossible = new ArrayList<>();

        HashSet<Case> visited = new HashSet<>();
        explore(this, pM, uniteDep, visited, casePossible);

        return casePossible;
    } 

    public void quitterLaCase() {

        if(!u.isEmpty()){
            u.remove(u.size() - 1);
            
        }
    }
    

    public Case(Plateau _plateau) {
        plateau = _plateau;
        u = new ArrayList<>();
    }

    public ArrayList<Unites> getUnites() {
        return u;
    }

    public int getNbUnites(){
        return u.size();
    }

    public void setBiome(Biomes _b){
        b = _b;
    }

    public Biomes getBiomes(){
        return b;
    }
    public int getRow(){
        return row;
    }
    public int getCol(){
        return col;
    }
    public void setRowCol(int rowPlateau, int colPlateau){
        this.row = rowPlateau;
        this.col = colPlateau;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Case)) return false;
        Case other = (Case) o;
        return row == other.row && col == other.col;
    }

    @Override
    public int hashCode() {
        return 31 * row + col;
    }

    public boolean getObstacle(){
        return b.getObstacle();
    }
   }
