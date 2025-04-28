package game_util.tile;

import game_util.*;
import game_util.building.*;
import game_util.resource.Resource;

/**
 * class to represent a tile in the game
 */
public abstract class Tile {
    
    /**
     * attributes of the class
     */
    protected String name;
    protected Resource resource;
    protected Player owner;
    protected Building building;

    /**
     * Constructor of the class Tile
     * @param resource the resource of the tile
     * @param owner the owner of the tile
     * @param building the building on the tile
     * @param name the name of the tile
     */
    public Tile(Resource resource, String name){
        this.name = name;
        this.resource = resource;
        this.owner = null;
        this.building = null;
    }

    /**
     * give us the resource of the tile
     * @return the resource of the tile
     */
    public Resource getResource(){
        return this.resource;
    }

    /**
     * give us the name of the tile
     * @return the name of the tile
     */
    public String getName(){
        return this.name;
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
    public void setOwner(Player player){
        this.owner = player; 
    }

    /**
     * set a building on the tile
     * @param building the building to put on the tile
     */
    public void setBuilding(Building building){
        this.building = building;
    }
    
    /**
     * allow to harvest according to the type of the tile
     */
    public abstract void harvest();

    /**
     * display the tile
     */
    public void displayTile() {
        if (name.length() >= 2) {
            System.out.print(name.substring(0, 2));
        } else {
            System.out.print(name);
        }
    }

    /**
     * display the building
     */
    public void displayBuilding(){
        if (this.building == null) 
            System.out.print("--");
        else
            System.out.print(this.building.getName().substring(0, 2));
    }

    /**
     * display the owner
     */
    public void displayOwner(){
        if (this.owner == null) 
            System.out.print("..");
        else
            System.out.print(this.owner.getName().substring(0, 2));
    }

}

