package game_util;

import game_util.building.Building;
import game_util.building.Port;

import java.util.*;

import game_util.resource.Ore;
import game_util.resource.Resource;
import game_util.resource.Sheep;
import game_util.resource.Warrior;
import game_util.resource.Wheat;
import game_util.resource.Wood;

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
        boolean ajout = false;
        for (Map.Entry<Resource, Integer> entry : this.allResources.entrySet()){
            if (entry.getKey().getName() == resource.getName()){
                entry.setValue(entry.getValue() + quantity);
                ajout = true;
                break;
            }
        }
        if (!(ajout)){
            this.allResources.put(resource, quantity);
        }
    }

    /**
     * Remove a resource to the player
     * @param resource the resource to remove
     * @param quantity the quantity of the resource
     */
    public void removeResource(Resource resource, int quantity){
        for (Map.Entry<Resource, Integer> entry : this.allResources.entrySet()){
            if (entry.getKey().getName() == resource.getName()){
                entry.setValue(entry.getValue() - quantity);
            }
        }
    }
    

    /**
     * Add a building to the player
     * @param building the building to add
     * @param quantity the quantity of the building
     */
    public void addBuilding(Building building, int quantity){
        boolean ajout = false;
        for (Map.Entry<Building, Integer> entry : this.allBuildings.entrySet()){
            if (entry.getKey().getName() == building.getName()){
                entry.setValue(entry.getValue() + quantity);
                ajout = true;
                break;
            }
        }
        if (!(ajout)){
            this.allBuildings.put(building, quantity);
        }
    }

    /**
     * Remove a building to the player
     * @param building the building to remove
     * @param quantity the quantity of the building
     */
    public void removeBuilding(Building building, int quantity){
        for (Map.Entry<Building, Integer> entry : this.allBuildings.entrySet()){
            if (entry.getKey().getName() == building.getName()){
                entry.setValue(entry.getValue() - quantity);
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
    //  * @param board : the board where you need to harvest
    //  **/
    // public void harvest(){
    //     for (Map.Entry<Building, Integer> entry : this.allBuildings.entrySet()){
    //         entry.getKey().harvest(this);
    //     }
    // }

    /**
     * Show all the resources that the player possesses
     */
    public void showRessources() {
        System.out.println("Le joueur " + this.name + " possède les ressources suivantes : ");
        for (Map.Entry<Resource, Integer> entry : this.allResources.entrySet()) {
            System.out.println(entry.getKey().getName() + " : " + entry.getValue());
        }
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

    /**
     * create a resource based on the name of the resource
     * @param name the name of the resource
     * @return the resource created
     * change for the hashmap of the player with all the ressources created at the beginning
     */
    public Resource createRessource(String name){
        switch (name){
            case "Ore":
                return new Ore();
            case "Wood":
                return new Wood();
            case "Wheat":
                return new Wheat();
            case "Sheep":
                return new Sheep();
            default:
                return null;
        }
    }

    /**
     * Exchange resources between a player and the game.
     * @param resourceToTrade The name of the resource to trade (must have at least 3 units).
     * @param resourceToReceive The name of the resource to receive.
    */
    public void exchangeRessources(String resourceToTrade, String resourceToReceive) {
        Map<Resource, Integer> resources = this.getAllResources();
        Resource newResource = createRessource(resourceToTrade);
        if (newResource == null || !resources.containsKey(newResource) || resources.get(newResource) < 3 || "Warrior".equals(newResource.getName())) {
            System.out.println("Échange impossible : Ressource invalide ou quantité insuffisante.");
            return;
        }

        Resource resource = createRessource(resourceToReceive);
        if (resource == null) {
            System.out.println("Échange impossible : Ressource à recevoir invalide.");
            return;
        }
        this.removeResource(newResource, 3);
        this.addResource(resource, 1);

        System.out.println("Échange effectué : 3 " + newResource.getName() + " contre 1 " + resource.getName());
    }



    /**
     * Exchange resources with a port if the player has access to one.
     * @param board The game board.
     * @param resourceToTrade The name of the resource to trade (must have at least 2 units).
     * @param resourceToReceive The name of the resource to receive.
     */
    public void exchangeRessourcesWithPort(Board board, String resourceToTrade, String resourceToReceive) {
        Port port = new Port();
        if (!port.hasPort(board, this)) {
            System.out.println("Échange impossible : Vous n'avez pas de port sur le plateau.");
            return;
        }
        Map<Resource, Integer> resources = this.getAllResources();

        // Vérifier que la ressource à échanger est valide et en quantité suffisante
        Resource newResource = createRessource(resourceToTrade);
        for (Map.Entry<Resource, Integer> entry : this.allResources.entrySet()) {
            if (entry.getKey().getName().equals(resourceToTrade)) {
                if (entry.getValue() < 2){
                System.out.println("Échange impossible : Ressource invalide ou quantité insuffisante.");
                return;
                }
            }
        }
        // Vérifier que la ressource à recevoir est valide
        Resource resource = createRessource(resourceToReceive);
        if (resource == null) {
            System.out.println("Échange impossible : Ressource à recevoir invalide.");
            return;
        }

        // Effectuer l'échange
        this.removeResource(newResource, 2);
        this.addResource(resource, 1);

        System.out.println("Échange effectué : 2 " + newResource.getName() + " contre 1 " + resource.getName());
    }

    
    
}
