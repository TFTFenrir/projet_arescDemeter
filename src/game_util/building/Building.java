 package game_util.building;

import java.util.Map;

import game_util.*;
import game_util.resource.Ore;
import game_util.resource.Resource;
import game_util.resource.Wheat;
import game_util.resource.Wood;

/**
 * class to represent a tile in the game
 */
public abstract class Building {

    /**
     * attributes of the class
     */
    protected int size;
    protected int multiplicatorResource;
    protected String name;

    /**
     * Constructor of the class Building
     * @param size the size of the building
     * @param multiplicatorResource the multiplicatorResource of the building
     * @param name the name of the building
     */
    public Building(int size, int multiplicatorResource, String name){
        this.size = size;
        this.multiplicatorResource = multiplicatorResource;
        this.name = name;
    }

    /**
     * give us the name of the building
     * @return the name of the building
     */
    public String getName(){
        return this.name;
    }

    /**
     * give us the size of the building
     * @return the size of the building
     */
    public int getSize(){
        return this.size;
    }

    /**
     * give us the multiplicatorResource of the building
     * @return the multiplicatorResource of the building
     */
    public int getMultiplicatorResource(){
        return this.multiplicatorResource;
    }
    /*
      give a description of the building
     */
    public String toString(){
        return this.name;
    }

<<<<<<< HEAD

=======
>>>>>>> a3717996c940a3d81e31cc374c80dfbf9c84086a
    /**
     * Return if th building can build in a position
     * @param pos the position 
     * @return boolean
     */
    public abstract boolean canBuildAt(Board board, Position pos);

    /**
     * Return if the building can build
     * @param player the player
     * @return boolean
     */
    public abstract boolean canBuild(Player player);
}
