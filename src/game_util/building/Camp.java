package game_util.building;

import game_util.*;
import game_util.resource.*;

public class Camp extends Building{

    public static final int nbMinToBuildCampWood = 2;
    public static final int nbMinToBuildCampOre = 3;
    
    /**
     * attributes of the class
     */
    protected int nbWarrior;
    
    /**
     * The constructor of the Camp
     */
    public Camp(){
        super(1,2,"Camp");
        this.nbWarrior = 1;
    }

    /**
     * give us the number of warrior in the camp
     * @return the number of warrior in the camp
     */
    public int getNbWarrior(){
        return this.nbWarrior;
    }

    /**
     * set the number of warrior in the camp
     * @param nbWarrior the number of warrior in the camp
     */
    public void setNbWarrior(int nbWarrior){
        this.nbWarrior = nbWarrior;
    }

    /**
     * Add a warrior to the camp
     * @param nbWarrior the number of warrior to add
     */
    public void addWarrior(int nbWarrior){
        this.nbWarrior += nbWarrior;
    }

    /**
     * remove a warrior from the camp
     * @param nbWarrior the number of warrior to remove
     */
    public void removeWarrior(int nbWarrior){
        this.nbWarrior -= nbWarrior;
    }

    /**
     * verify if the player can build a camp at a specific position
     * @param board the board of the game
     * @param pos the position where the player wants to build the camp
     */
    public boolean canBuildAt(Board board, Position pos) {
        return board.getTile(pos).getBuilding() instanceof Army;
    }

    /**
     * verify if the player can upgrade his army at position pos into a camp
     * @param board the board of the game
     * @param pos the position where the player wants to build the camp
     * @param player the player that want to upgrade his army
     */
    public boolean canUpgrade(Board board, Position pos, Player player) {
        return canBuild(player) && canBuildAt(board, pos) && board.getTile(pos).getOwner().getName().equals(player.getName());
    }

    /**
     * verify if a player can build a camp with his resources
     * @param player the player who wants to build the army
     * @return boolean if the army can be build
     */
    public boolean canBuild(Player player) {
        return player.hasResource(new Wood(), nbMinToBuildCampWood) && player.hasResource(new Ore(), nbMinToBuildCampOre);
    }

    

}
