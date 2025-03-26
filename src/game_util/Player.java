package game_util;

import game_util.building.Building;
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
    private int score;
    private Map<Resource, Integer> allResources;
    private Map<Building, Integer> allBuildings;

    /**
     * Constructor of the class Player
     * @param name the name of the player
     */
    public Player(String name){
        this.name = name;
        this.score = 0;
        this.allResources = new HashMap<Resource, Integer>();
        this.allBuildings = new HashMap<Building, Integer>();
    }

    /**
     * Give us the name of the player
     * @return the name of the player
     */
    public String getName(){
        return this.name;
    }

    /**
     * Give us the score of the player
     * @return the score of the player
     */
    public int getScore(){
        return this.score;
    }

    /**
     * Give us the resources of the player
     * @return the resources of the plyer
     */
    public Map<Resource, Integer> getAllResources(){
        return this.allResources;
    }

    /**
     * Give us the buildings of the player
     * @return  the buildings of the player
     */
    public Map<Building, Integer> getAllBuildings(){
        return this.allBuildings;
    }
    
    /**
     * Give us the count of resource of the player
     * @return the count of resource of the player
     */
    public int countOfResource(){
        return this.getAllResources().size();
    }

    /**
     * Add a score to the player
     * @param score the score to add
     */
    public void addScore(int score){
        this.score += score;
    }

    /**
     * Give us the count of building of the player
     * @return the count of building of the player
     */     
    public int countOfBuilding(){
        return this.allBuildings.size();
    }

    /**
     * Show the player and his resources
     * @return presentation of the player
     */
    public String toString(){
        return "Le joueur " + this.name + " possède " + this.countOfResource() + " ressources et " + this.countOfBuilding() + " buildings.";
    }

    /** 
     * Add a resource to the player
     * @param resource the resource to add
     * @param quantity the quantity of the resource
     */
    public void addResource(Resource resource, int quantity){
        if (this.allResources.containsKey(resource)){
            this.allResources.put(resource, this.allResources.get(resource) + quantity);
        } else {
            this.allResources.put(resource, quantity);
        }
    }

    /**
     * Remove a resource to the player
     * @param resource the resource to remove
     * @param quantity the quantity of the resource
     */
    public void removeResource(Resource resource, int quantity){
        if (this.allResources.containsKey(resource)){
            int newQuantity = this.allResources.get(resource) - quantity;
            if (newQuantity > 0) {
                this.allResources.put(resource, newQuantity);
            } else {
                this.allResources.remove(resource);
            }
        }
    }

    /**
     * Add a building to the player
     * @param building the building to add
     * @param quantity the quantity of the building
     */
    public void addBuilding(Building building, int quantity){
        if (this.allBuildings.containsKey(building)){
            this.allBuildings.put(building, this.allBuildings.get(building) + quantity);
        } else {
            this.allBuildings.put(building, quantity);
        }
    }

    /**
     * Remove a building to the player
     * @param building the building to remove
     * @param quantity the quantity of the building
     */
    public void removeBuilding(Building building, int quantity){
        if (this.allBuildings.containsKey(building)){
            int newQuantity = this.allBuildings.get(building) - quantity;
            if (newQuantity > 0) {
                this.allBuildings.put(building, newQuantity);
            } else {
                this.allBuildings.remove(building);
            }
        }
    }

    /**
     * say if the player can trade his resources
     * @return true if the player can trade, else false
     */
    public boolean canPlayerTrade(){
        for (Map.Entry<Resource, Integer> entry : this.allResources.entrySet()){
            if (entry.getValue() > 3 ){
                return true; // Return True if one of the resources can be trade
            }
        }
        return false; // Return false if none of the player's resources can be trade
    }

    // /**
    //  * harvest the ressources during a turn
    //  */
    // public void harvest(){
    //     for (Map.Entry<Building, Integer> entry : this.allBuildings.entrySet()){
    //         entry.getKey().harvest(this);
    //     }
    // }

    /**
     * Show all the resources that the player possesses
     */
    public void showRessources() {
        StringBuilder sb = new StringBuilder();
        sb.append("--->").append(this.name).append(": [ ");
        for (Map.Entry<Resource, Integer> entry : this.allResources.entrySet()) {
            sb.append(entry.getKey().getName()).append("(").append(entry.getValue()).append(") ");
        }
        sb.append("](").append(this.getWarriorCount()).append(" warriors)");
        System.out.println(sb.toString());
    }

    /**
     * Get the count of warriors the player possesses
     * @return the count of warriors
     */
    private int getWarriorCount() {
        int warriorCount = 0;
        for (Map.Entry<Resource, Integer> entry : this.allResources.entrySet()) {
            if (entry.getKey().getName().equalsIgnoreCase("Warrior")) {
                warriorCount = entry.getValue();
                break;
            }
        }
        return warriorCount;
    }

    
    
}
