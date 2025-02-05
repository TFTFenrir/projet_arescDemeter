package game_util.building;

import java.util.Map;

import game_util.Player;
import game_util.resource.Resource;

public class Camp extends Building{

    /**
     * attributes of the class
     */
    protected int nbWarrior;
    
    /**
     * constructor of the class
     * @param name the name of the camp
     */
    public Camp(String name){
        super(1,1,name);
        this.nbWarrior = 1;
    }

    /**
     * verify if the player can evolute his army in camp with his resources
     */
    public void canBuildCamp(Player player){
        Map<Resource, Integer> resources = player.getAllResources();
        
    }

}
