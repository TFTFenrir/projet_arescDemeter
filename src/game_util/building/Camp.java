package game_util.building;

import java.util.Map;

import game_util.Player;
import game_util.resource.Ore;
import game_util.resource.Resource;
import game_util.resource.Wood;
import game_util.tile.Tile;

public class Camp extends Army{

    /**
     * attributes of the class
     */
    protected int nbWarrior;
    
    /**
     * The constructor of the Army
     */
    public Camp(int size, int multiplicatorResource, String name){
        super(1,2,"Camp");
        this.nbWarrior = 1;
    }

    /**
     * verify if a player can build a camp with his resources
     * @return boolean if the camp can be build
     */
    public boolean canBuildCamp(Player player){
        Map<Resource, Integer> resources = player.getAllResources();
        Wood wood = new Wood();
        Ore ore = new Ore();
        if (resources.containsKey(wood) && resources.containsKey(ore) && resources.get(wood) >= 2 && resources.get(ore) >= 3){
            return true;
        }
        else {
            return false;
        }
    }

}
