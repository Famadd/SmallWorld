package modele.plateau;

import java.util.ArrayList;
import java.util.Random;
import modele.jeu.Biomes;
import modele.jeu.Desert;
import modele.jeu.Foret;
import modele.jeu.Montagne;
import modele.jeu.Plaine;


public class Plateau34J extends Plateau {
    public Plateau34J() {
        super(7,7);
    }

    @Override
    public void initialiser() {

        Biomes plaine = new Plaine();
        Biomes desert = new Desert();
        Biomes montagne = new Montagne();
        Biomes foret = new Foret();

        Random rand = new Random();

        ArrayList<Biomes> tabBiomes = new ArrayList<>();
        tabBiomes.add(plaine);
        tabBiomes.add(desert);
        tabBiomes.add(montagne);
        tabBiomes.add(foret);
 
        for (int x = 0; x < SIZE_X; x++) {
            for (int y = 0; y < SIZE_Y; y++) {
                if(grilleCases[x][y].getBiomes() == null){
                    int n;
                    if(x == SIZE_X-1 && y == SIZE_Y-1){
                        grilleCases[x][y].setBiome(tabBiomes.get(rand.nextInt(tabBiomes.size())));
                    }
                    else{
                        do{
                            n = rand.nextInt(tabBiomes.size());

                        }while(tabBiomes.get(n).getCompteur() >= (SIZE_X * SIZE_Y / 4));
                    
                    
                        tabBiomes.get(n).incrementCompteur();
                        Biomes biome;
                        switch (n) {
                            case 0 -> biome = new Plaine();
                            case 1 -> biome = new Desert();
                            case 2 -> biome = new Montagne();
                            case 3 -> biome = new Foret();
                            default -> biome = new Plaine();
                        }

                        grilleCases[x][y].setBiome(biome);
                    }

                    Random random = new Random();
                    float chanceObstacle = 0.10f;

                    if (random.nextFloat() < chanceObstacle) {
                        grilleCases[x][y].getBiomes().setObstacle(true);
                    }

                }
            }

        }
    
        setChanged();
        notifyObservers();

    }
}
