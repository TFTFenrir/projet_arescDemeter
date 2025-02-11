package game_util.building;

import game_util.Board;
import game_util.Position;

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

    @Override
    public boolean canBuildAt(Board board, Position pos) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'canBuildAt'");
    }

    /**
     * verify if a player can build a camp with his resources
     * @return boolean if the camp can be build
     */
    // public boolean canBuildCamp(Player player){
    //     Map<Resource, Integer> resources = player.getAllResources();
    //     Wood wood = new Wood();
    //     Ore ore = new Ore();
    //     if (resources.containsKey(wood) && resources.containsKey(ore) && resources.get(wood) >= 2 && resources.get(ore) >= 3){
    //         return true;
    //     }
    //     else {
    //         return false;
    //     }
    // }

}
