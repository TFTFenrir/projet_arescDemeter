package game_util.building;

import game_util.*;
import game_util.resource.Resource;
import game_util.resource.Sheep;
import game_util.resource.Warrior;
import game_util.resource.Wheat;
import game_util.resource.Wood;
import game_util.tile.terrestre.Terrestrial;
import java.util.Map;

/**
 * class to represent an army in the game
 */
public class Army extends Building{

    private static final int nbMinToBuildArmyWarrior = 1;
    private static final int nbMinToBuildArmyWood = 1;
    private static final int nbMinToBuildArmySheep = 1;
    private static final int nbMinToBuildArmyWheat = 1;
    private static final int nbMaxForAnArmy = 5;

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
        Warrior warrior = new Warrior();
        Wood wood = new Wood();
        Wheat wheat = new Wheat();
        Sheep sheep = new Sheep();
        System.out.println(resources);
        return ((resources.containsKey(warrior)) && (resources.get(warrior) >= nbMinToBuildArmyWarrior))
            && ((resources.containsKey(wood)) && (resources.get(wood) >= nbMinToBuildArmyWood))
            && ((resources.containsKey(wheat)) && (resources.get(wheat) >= nbMinToBuildArmyWheat))
            && ((resources.containsKey(sheep)) && ((resources.get(sheep) >= nbMinToBuildArmySheep)));
    }

    /**
     * verify if a Building can be buiding at the position give in parameter
     * @param board the board
     * @param pos the position
     */
    public boolean canBuildAt(Board board, Position pos){
        return ((board.getTile(pos) instanceof Terrestrial) && board.getTile(pos).getOwner() == null);
    }

    public boolean buildArmy(Player player, Board board, Position pos){
        if (this.canBuild(player) && this.canBuildAt(board, pos)){
            player.removeResource(new Wood(), nbMinToBuildArmyWood);
            player.removeResource(new Wheat(), nbMinToBuildArmyWheat);
            player.removeResource(new Sheep(), nbMinToBuildArmySheep);
            player.removeResource(new Warrior(), nbMinToBuildArmyWarrior);
            board.setBuilding(pos, this);
            return true;
        }
        return false;
    }



    
}
