package game_util.tile;

import game_util.*;
import game_util.resource.Resource;

/**
 * class to represent a tile in the game
 */
public abstract class Tile {
    
    /**
     * attributes of the class
     */
    protected Resource resource;
    protected Player owner;
    protected Building building;

    /**
     * Constructor of the class Tile
     * @param resource the resource of the tile
     * @param owner the owner of the tile
     * @param building the building on the tile
     */
    public Tile(){
        this.resource = resource;
        this.owner = owner;
        this.building = building;
    }

    /**
     * give us the resource of the tile
     * @return the resource of the tile
     */
    public Resource getResource(){
        return this.resource;
    }

    /**
     * give us the owner of the tile
     * @return the owner of the tile
     */
    public Player getOwner(){
        return this.owner;
    }

    /**
     * give us the building on the tile
     * @return the building on the tile
     */
    public Building getBuilding(){
        return this.building;
    }

    /**
     * set the owner of the tile
     * @param p the player who will be the owner of the tile
     */
    public void setOwner(Player p){
        this.owner = p; 
    }

    /**
     * set a building on the tile
     * @param building the building to put on the tile
     */
    //public abstract void putBuilding(Building building);
    
    /**
     * allow to harvest according to the type of the tile
     */
    //public abstract void harvest();

    /**
     * display the tile
     * @return the tile
     */
<<<<<<< HEAD
    public abstract String displayTile();
    

    
}
=======
    public abstract void displayTile();
    }

>>>>>>> 596b91db2f7727b4add9226814769394a2392f43
