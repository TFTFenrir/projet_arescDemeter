package game_util;

import game_util.building.*;
import java.util.*;
import game_util.resource.*;
import game_util.tile.*;

/**
 * Class to represent a player in the game
 */
public class Player{

    /**
     * attribute of the class Player
     */
    private int nbMinRessourcesToTradeWithoutAPort = 3;
    private int nbMinRessourcesToTradeWithAPort = 2;
    protected String name;
    protected int score;
    protected Map<Resource, Integer> allResources;
    protected Map<Building, Integer> allBuildings;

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
     * initialise the player with the all  resources at 0 
     */
    public void initialisePlayer(){
        this.allResources.put(new Ore(), 0);
        this.allResources.put(new Wood(), 0);
        this.allResources.put(new Wheat(), 0);
        this.allResources.put(new Sheep(), 0);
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
            if (entry.getKey().getName().equals(resource.getName())){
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
            if (entry.getKey().getName().equals(resource.getName())){
                entry.setValue(entry.getValue() - quantity);
            }
        }
    }

    /**
     * Check if the player has a certain quantity of a resource
     * @param resource the resource to check
     * @return true if the player has enough of the resource, false otherwise
        */
    public boolean hasResource(Resource resource, int quantity) {
        for (Map.Entry<Resource, Integer> entry : this.allResources.entrySet()){
            if (entry.getKey().getName().equals(resource.getName())){
                return entry.getValue() >= quantity;
            }
        }
        return false;
    }

    /**
     * Check if the player has a building
     * @param building the building to check
     * @return boollean true if the player has the building, false otherwise
     */
    public boolean hasBuilding(Building building) {
        for (Map.Entry<Building, Integer> entry : this.allBuildings.entrySet()){
            if (entry.getKey().getName().equals(building.getName())){
                return true;
            }
        }
        return false;
    } 

    /**
     * Get the quantity of a resource
     * @param resource the resource to get the quantity
     * @return the quantity of the resource
     */
    public int getQuantityOfResource(Resource resource){
        for (Map.Entry<Resource, Integer> entry : this.allResources.entrySet()){
            if (entry.getKey().getName().equals(resource.getName())){
                return entry.getValue();
            }
        }
        return 0;
    } 

    /**
     * Get the quantity of a building
     * @param building the building to get the quantity
     * @return the quantity of the resource
     */
    public int getQuantityOfBuilding(Building building){
        for (Map.Entry<Building, Integer> entry : this.allBuildings.entrySet()){
            if (entry.getKey().getName().equals(building.getName())){
                return entry.getValue();
            }
        }
        return 0;
    } 

    /**
     * Check if the player has a building at a certain position
     * @param building the building to check
     * @return true if the player has enough of the building, false otherwise
     */
    public boolean hasBuilding(Building building, Position pos) {
        for (Map.Entry<Building, Integer> entry : this.allBuildings.entrySet()){
            if (entry.getKey().getName().equals(building.getName())){
                return true;
            }
        }
        return false;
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
    public void removeBuilding(Building building, int quantity) {
        // Parcours de chaque entrée dans la map des bâtiments
        for (Map.Entry<Building, Integer> entry : this.allBuildings.entrySet()) {
            Building currentBuilding = entry.getKey(); // Le bâtiment actuel
            Integer currentQuantity = entry.getValue(); // La quantité du bâtiment actuel
            // Vérifie si le nom du bâtiment correspond à celui que l'on veut supprimer
            if (currentBuilding.getName().equals(building.getName())) {
                // Si la quantité à supprimer est inférieure à ou égale à la quantité actuelle
                if (currentQuantity >= quantity) {
                    // Réduit la quantité du bâtiment
                    entry.setValue(currentQuantity - quantity);
    
                    // Si la quantité tombe à 0 ou moins, on enlève complètement le bâtiment
                    if (currentQuantity - quantity <= 0) {
                        this.allBuildings.remove(currentBuilding);
                        System.out.println("Le bâtiment " + building.getName() + " a été complètement supprimé.");
                    }
                }else{
                    this.allBuildings.remove(currentBuilding);
                        System.out.println("Le bâtiment " + building.getName() + " a été complètement supprimé.");
                }   
                return; 
            }
        }
        System.out.println("Bâtiment " + building.getName() + " non trouvé.");
    }
    

    /**
     * say if the player can trade his resources
     * @return true if the player can trade, else false
     */
    public boolean canPlayerTradeWithPort(){
        for (Map.Entry<Resource, Integer> entry : this.allResources.entrySet()){
            if (entry.getValue() > nbMinRessourcesToTradeWithAPort){
                return true; // Return True if one of the resources can be trade
            }
        }
        return false; // Return false if none of the player's resources can be trade
    }

    /**
     * say if the player can trade his resources
     * @return true if the player can trade, else false
     */
    public boolean canPlayerTradeWithoutPort(){
        for (Map.Entry<Resource, Integer> entry : this.allResources.entrySet()){
            if (entry.getValue() > nbMinRessourcesToTradeWithoutAPort){
                return true; // Return True if one of the resources can be trade
            }
        }
        return false; // Return false if none of the player's resources can be trade
    }

    /**
     * harvest the resources of the player
     * @param board the board of the game
     */
    public void harvest(Board board){
        List<Position> positions = board.getTilesByOwner(this);
        for (Position pos : positions){
            Tile tile = board.getTile(pos);
            this.addResource(tile.getResource(), tile.getBuilding().getMultiplicatorResource());
        }
    }

    /**
     * Show all the resources that the player possesses
     */
    public void showRessources() {
        System.out.println("Le joueur " + this.name + " possède les ressources suivantes :");
        for (Map.Entry<Resource, Integer> entry : this.allResources.entrySet()) {
            System.out.println(entry.getKey().getName() + " : " + entry.getValue());
        }
    }

    /**
     * Show all the building that the player possesses
     */
    public void showBuilding() {
        System.out.println("Le joueur " + this.name + " possède les bâtiments suivants :");
        for (Map.Entry<Building, Integer> entry : this.allBuildings.entrySet()) {
            System.out.println(entry.getKey().toString() + " : " + entry.getValue());
        }
    }

    /**
     * Get the count of warriors the player possesses
     * @return the count of warriors
     */
    public int getWarriorCount() {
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
    public Resource createResource(String name){
        String nameLower = name.toLowerCase();
        switch (nameLower){
            case "ore":
                return new Ore();
            case "wood":
                return new Wood();
            case "wheat":
                return new Wheat();
            case "sheep":
                return new Sheep();
            case "thief":
                return new Thief();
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
        Resource resourceToTradeObj = null;
        for (Resource r : this.allResources.keySet()) {
            if (r.getName().equalsIgnoreCase(resourceToTrade)) {
                resourceToTradeObj = r;
                break;
            }
        }
        
        if (resourceToTradeObj == null || this.allResources.get(resourceToTradeObj) < 3 || "Warrior".equals(resourceToTrade)) {
            System.out.println("Échange impossible : Ressource invalide ou quantité insuffisante.");
            return;
        }
    
        Resource resourceToReceiveObj = createResource(resourceToReceive);
        if (resourceToReceiveObj == null) {
            System.out.println("Échange impossible : Ressource à recevoir invalide.");
            return;
        }
    
        this.removeResource(resourceToTradeObj, 3);
        this.addResource(resourceToReceiveObj, 1);
    
        System.out.println("Échange effectué : 3 " + resourceToTradeObj.getName() + " contre 1 " + resourceToReceiveObj.getName());
        System.out.println("Ressources restantes : " + this.allResources.get(resourceToTradeObj) + " " + resourceToTradeObj.getName() + " et " + this.getQuantityOfResource(resourceToReceiveObj) + " " + resourceToReceiveObj.getName());
    }

    /**
    * Exchange resources with a port if the player has access to one.
    *  @param board The game board.
    * @param resourceToTrade The name of the resource to trade (must have at least 2 units).
    * @param resourceToReceive The name of the resource to receive.
    */
    public void exchangeRessourcesWithPort(String resourceToTrade, String resourceToReceive) {
        Resource resourceToTradeObj = null;
        boolean PortFound = false;
        for (Building b : this.allBuildings.keySet()) {
            if (b instanceof Port) {
                PortFound = true;
            }
        }
        if (!PortFound){
            System.out.println("Vous ne possédez pas de port");
            return;
        }
        for (Resource r : this.allResources.keySet()) {
            if (r.getName().equalsIgnoreCase(resourceToTrade)) {
                resourceToTradeObj = r;
                break;
            }
        }
        if (resourceToTradeObj == null || this.allResources.get(resourceToTradeObj) < 2 || "Warrior".equals(resourceToTrade)) {
            System.out.println("Échange impossible : Ressource invalide ou quantité insuffisante.");
            return;
        }
        Resource resourceToReceiveObj = createResource(resourceToReceive);
        if (resourceToReceiveObj == null) {
            System.out.println("Échange impossible : Ressource à recevoir invalide.");
            return;
        }
        this.removeResource(resourceToTradeObj, 2);
        this.addResource(resourceToReceiveObj, 1);
        System.out.println("Échange effectué : 2 " + resourceToTradeObj.getName() + " contre 1 " + resourceToReceiveObj.getName());
        } 

    /**
     * Add a Warrior to the player
     */
    public void add5Warrior(){
        this.addResource(new Warrior(), 5);
        this.removeResource(new Ore(), 2);
        this.removeResource(new Sheep(), 2);
        this.removeResource(new Wheat(), 1);
    }

    /**
     * buy a secret weapon
     */
    public void buySecretWeapon(){
        this.removeResource(new Wheat(), 1);
        this.removeResource(new Wood(), 1);
        this.addResource(new SecretWeapon(), 1);
    }

    /**
     * clear all the resources of the player
     */
    public void clearAllResources(){
        for (Map.Entry<Resource, Integer> entry : this.allResources.entrySet()){
            entry.setValue(0);
        }
    }
    /**
     * clear all the buildings of the player
     */
    public void clearAllBuildings(){
        for (Map.Entry<Building, Integer> entry : this.allBuildings.entrySet()){
            entry.setValue(0);
        }
    }

    public void setName(String name) {
        this.name = name;
    }

}

