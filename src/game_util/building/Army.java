package game_util.building;

import java.util.Map;

import game_util.*;
import game_util.resource.Resource;
import game_util.resource.Warrior;

/**
 * class to represent an army in the game
 */
public class Army extends Building{

    private static final int nbMinToBuildArmy = 1;

    /**
     * attributes of the class Army
     */
    protected int size;
    protected int multiplicatorResource ;
    protected String name;
    protected int nbWarrior;

    /**
     * The constructor of the Army
     */
    public Army(){
        super(1,1,"Army");
        this.nbWarrior = 1;
    }

    /**
     * Said if a player can build an army here
     * @return boolean if the army can be build
     */
    public boolean canBuildArmy(Player player){
        Map<Resource, Integer> resources = player.getAllResources();
        Warrior warrior = new Warrior();
        if (resources.containsKey(warrior) && resources.get(warrior) >= nbMinToBuildArmy){
            return true;
        }
        else {
            return false;
        }
    }


    
}
