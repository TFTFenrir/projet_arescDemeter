package game_util.building;

import game_util.*;
import game_util.resource.*;
import game_util.tile.*;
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
    public void addWarrior(int nbWarrior){
        this.nbWarrior += nbWarrior;
    }

    /**
     * remove a warrior from the army
     */
    public void removeWarrior(int nbWarrior){
        this.nbWarrior -= nbWarrior;
    }

    /**
     * set the number of warrior in the army
     */
    public void setNbWarrior(int nbWarrior){
        this.nbWarrior = nbWarrior;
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
     * Methode that return if a warrior can be added
    */
    public boolean notMaxWarrior(){
        return this.nbWarrior < 6;
    }


    /**
     * verify if the player has a port or a building on the island
     * @param board the board of the game
     * @param player the player who wants to build the camp
     * @return boolean if the player has two buildings on every islands
     */
    public boolean canBuildArmyOnIsland(Board board, Player player, Position pos){
        List<List<Position>> islands = board.getIslands();
        for (List<Position> island : islands){
            if (island.contains(pos)){
                boolean playerOwnsIsland = false;
                for (Position position : island){
                    Tile tile = board.getTile(position);
                    if (tile.getOwner() == player){
                        playerOwnsIsland = true;
                        break;
                    }
                }
                if (playerOwnsIsland){
                    return true;
                }
            }
        }
        return player.hasBuilding(new Port());
    }

    /**
     * verify if an army can be build with the resources of a player during the game
     * @param player the player who wants to build the army
     * @return boolean if the army can be build
     */
    public boolean canBuild(Player player) {
        return player.hasResource(new Warrior(), nbMinToBuildArmyWarrior) &&
               player.hasResource(new Wheat(), nbMinToBuildArmyWheat) &&
               player.hasResource(new Wood(), nbMinToBuildArmyWood) &&
               player.hasResource(new Sheep(), nbMinToBuildArmySheep);
    }

    /**
     * verify if a Building can be buiding at the position give in parameter
     * @param board the board
     * @param pos the position
     */
    public boolean canBuildAt(Board board, Position pos){
        return ((board.getTile(pos) instanceof Terrestrial) && board.getTile(pos).getOwner() == null);
    }

    /*
     * Display the army
     * @return the string of the army
     */
    public String toString(){
        return this.name + '(' + this.nbWarrior + "Warriors" + ')'  ;
    }
}
