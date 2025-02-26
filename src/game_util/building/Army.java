package game_util.building;

import game_util.*;
import game_util.resource.*;
import game_util.tile.terrestre.*;
import java.util.*;

/**
 * class to represent an army in the game
 */
public class Army extends Building{

    public static final int nbMinToBuildArmyWarrior = 1;
    public static final int nbMinToBuildArmyWood = 1;
    public static final int nbMinToBuildArmySheep = 1;
    public static final int nbMinToBuildArmyWheat = 1;
    public static final int nbMaxForAnArmy = 5;

    /**
     * attributes of the class Army
     */
    protected int nbWarrior;

    /**
     * The constructor of the Army
     */
    public Army(){
        super(1,1,"Army");
        this.nbWarrior = 1;
    }


    /**
     * give us the number of warrior in the army
     */
    public int getNbWarrior(){
        return this.nbWarrior;
    }

    /**
     * add a warrior to the army
     */
    public void addWarrior(){
        this.nbWarrior++;
    }

    /**
     * verify if the number of warrior in the army is greater than 5
     * @return boolean if the number of warrior is greater than 5
     */
    public boolean verifyNbWarrior(){
        return this.nbWarrior <= nbMaxForAnArmy;
    }

    /**
     * method to evolute an army to a camp
     */
    public void evoluteToCamp(){
        this.multiplicatorResource += 1;
        this.name = "Camp";
    }

    /**
     * verify if an army can be build with the resources of a player during the game
     * il faudra ajouter une méthode pour construire des armées au début du jeu
     * ici cela coûte 1 bois, 1 mouton, 1 blé et il faut disposer d’au moins un guerrier dans son 
     * stock pour installer une armée
     * @param player the player who wants to build the army
     * @return boolean if the army can be build
     */
    public boolean canBuild(Player player){
        Map<Resource, Integer> resources = player.getAllResources();
        boolean hasWarrior = false;
        boolean hasEnoughtwarrior = false;
        boolean hasWeat = false;
        boolean hasEnoughtWeat = false;
        boolean hasWood = false;
        boolean hasEnoughtWood = false;
        boolean hasSheep = false;
        boolean hasEnoughtSheep = false;
        for (Map.Entry<Resource, Integer> entry : resources.entrySet()){
            if (entry.getKey() instanceof Warrior){
                hasWarrior = true;
                if (hasWarrior){
                    hasEnoughtwarrior = entry.getValue() >= nbMinToBuildArmyWarrior;
                }
            }
            if (entry.getKey() instanceof Wheat){
                hasWeat = true;
                if (hasWeat){
                    hasEnoughtWeat = entry.getValue() >= nbMinToBuildArmyWheat;
                }
            }
            if (entry.getKey() instanceof Wood){
                hasWood = true;
                if (hasWood){
                    hasEnoughtWood = entry.getValue() >= nbMinToBuildArmyWood;
                }
            }
            if (entry.getKey() instanceof Sheep){
                hasSheep = true;
                if (hasSheep){
                    hasEnoughtSheep = entry.getValue() >= nbMinToBuildArmySheep;
                }
            }
        }
        System.out.println("hasWarrior : " + hasEnoughtwarrior);
        return hasWarrior && hasEnoughtwarrior && hasWeat && hasEnoughtWeat && hasWood && hasEnoughtWood && hasSheep && hasEnoughtSheep;
    }

    /**
     * verify if a Building can be buiding at the position give in parameter
     * @param board the board
     * @param pos the position
     */
    public boolean canBuildAt(Board board, Position pos){
        return ((board.getTile(pos) instanceof Terrestrial) && board.getTile(pos).getOwner() == null);
    }
    
}
