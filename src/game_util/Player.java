package game_util;

import java.util.*;

import game_util.resource.Resource;

/**
 * Class to represent a player in the game
 */
public class Player{

    /**
     * attribute of the class Player
     */
    private String name;
    private Map<Resource, Integer> allResources;

    /**
     * Constructor of the class Player
     * @param name the name of the player
     */
    public Player(String name){
        this.name = name;
        this.allResources = new HashMap<Resource, Integer>();
    }

    /**
     * give us the name of the player
     * @return the name of the player
     */
    public String getName(){
        return this.name;
    }

    /**
     * show the player and his resources
     */
    public String toString(){
        return "Le joueur " + this.name + "possède " + this.allResources + " ressources.";
    }
}