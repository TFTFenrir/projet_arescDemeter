package game_util.building;

import java.util.Map;

import game_util.Board;
import game_util.Player;
import game_util.Position;
import game_util.resource.Ore;
import game_util.resource.Resource;
import game_util.resource.Wood;
import game_util.tile.terrestre.Terrestrial;

public class Camp extends Building{

    /**
     * attributes of the class
     */
    protected int nbWarrior;
    
    /**
     * The constructor of the Camp
     */
    public Camp(){
        super(1,2,"Camp");
    }

    /**
     * verify if the player can build a camp at a specific position
     * @param board the board of the game
     * @param pos the position where the player wants to build the camp
     */
    public boolean canBuildAt(Board board, Position pos) {
        return ((board.getTile(pos) instanceof Terrestrial) && board.getTile(pos).getOwner() == null);
    }

    /**
     * verify if a player can build a camp with his resources
     * @return boolean if the camp can be build
     */
    public boolean canBuild(Player player){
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
