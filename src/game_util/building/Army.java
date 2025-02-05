package game_util.building;

import game_util.*;

public class Army extends Building{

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
        if (player.getAllResources()['Warrior'] > 0 ){
            return true
        }
        else {
            return false;
        }
    }


    
}
