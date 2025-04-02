package game;

import game_util.*;
import game_util.resource.Resource;
import game_util.resource.SecretWeapon;
import game_util.resource.Ore;
import game_util.resource.Wood;

import java.util.*;

/**
 * class to represent the Ares game
 */
public class Ares extends Game {

    protected Board board;
    protected int nbPlayers;
    protected Player[] players;
    protected String objective;

    /** 
     * The constructor of the Ares game
     */
    public Ares(int size, int nbPlayers){
        super(size, nbPlayers);
        this.objective = chooseObjective();
    }


    public void playATurn(Player player, int n){
        // Afficher le tour 
        // Recolter les resources de chaque joueurs et les afficher
        // Afficher le joueur qui va jouer
        // Afficher les actions possibles
        // afficher les resultats ainsi que le joueur suivant
        System.out.println("###   Tour " + n + "   ###");
        for (int i = 0; i < this.nbPlayers; i ++){
            // En gros, faut faire une méthode harvest dans player pour recolter les ressources des batiments et faire une dans batiments pour prendre en compte les multiplicateurs
        }

    }  
    
    /**
     * method to choose the objective of the game
     * @return the objective
     */
    public String chooseObjective() {
        List<String> objectives = new ArrayList<>();

        int boardSize = this.board.getSize();
        int conquestGoal = (int) ((Math.pow(boardSize, 2)) * (1 / 9));

        objectives.add("Conquérir " + conquestGoal + " cases");
        objectives.add("Construire 3 bâtiments");
        objectives.add("Capturer 1 île");
        objectives.add("Avoir 20 guerriers installés");

        int alea = (int) (Math.random() * objectives.size());
        return objectives.get(alea);
    }

    /**
     * method to calculate the score of a player
     * @param player the player
     */
    public void calculateScore(Player player){
        int score = 0;
        int boardSize = this.board.getSize();
        int conquestGoal = (int) ((Math.pow(boardSize, 2)) * (1 / 9));

        if (this.objective.equals("Conquérir " + conquestGoal + " cases")){
            score = this.board.getTilesByOwner(player).size();
        } else if (this.objective.equals("Construire 3 bâtiments")){
            score = player.countOfBuilding(); 
        } else if (this.objective.equals("Capturer 1 île")){
            score = this.board.getIslandsByOwner(player).size();
        } else if (this.objective.equals("Avoir 20 guerriers installés")){
            score = this.board.countOfWarriorInCampOrInArmyByPlayer(player);
        }
        player.addScore(score);
    }

    /**
     * method to know if a player is the winner
     * @return the winner
     */
    public Player isWinner(){
        Player winner = null;
        int boardSize = this.board.getSize();
        int conquestGoal = (int) ((Math.pow(boardSize, 2)) * (1 / 9));
        
        for (int i = 0; i < this.nbPlayers; i++){
            if (this.objective.equals("Conquérir " + conquestGoal + " cases")){
                if (this.board.getTilesByOwner(this.players[i]).size() >= conquestGoal){
                    winner = this.players[i];
                }
            } else if (this.objective.equals("Construire 3 bâtiments")){
                if (this.players[i].countOfBuilding() >= 3){
                    winner = this.players[i];
                }
            } else if (this.objective.equals("Capturer 1 île")){
                if (this.board.getIslandsByOwner(this.players[i]).size() >= 1){
                    winner = this.players[i];
                }
            } else if (this.objective.equals("Avoir 20 guerriers installés")){
                if (this.board.countOfWarriorInCampOrInArmyByPlayer(this.players[i]) >= 20){
                    winner = this.players[i];
                }
            }
        }
        return winner;
    }

    public void startGame(){
        //TODO
    }

    /**
     * method to check if a player can buy a secret weapon
     * @param player
     * @return true if the player can buy a secret weapon, false otherwise
     */
    public boolean canBuySecretWeapon(Player player) {
        Map<Resource, Integer> resources = player.getAllResources();
        boolean hasEnoughtOre = false;
        boolean hasEnoughtWood = false;
        for (Map.Entry<Resource, Integer> entry : resources.entrySet()) {
            if (entry.getKey() instanceof Ore) {
                hasEnoughtOre = entry.getValue() >= 1;
            } else if (entry.getKey() instanceof Wood) {
                hasEnoughtWood = entry.getValue() >= 1;
            }
        }
        return hasEnoughtOre && hasEnoughtWood;
    }

    /**
     * If the player can buy a secret weapon, he buys it
     * @param player
     */
    public void buySecretWeapon(Player player){
        if (canBuySecretWeapon(player)){
            player.removeResource(new Ore(), 1);
            player.removeResource(new Wood(), 1);
            player.addResource(new SecretWeapon(), 1);
            System.out.println("You bought a secret weapon");
        } else {
            System.out.println("You can't buy a secret weapon");
        }
    }

    /**
     * Method to check if a position is in range of a warrior
     */
    public boolean isInRangeOfWarrior(Player player, Position pos_warrior, Position pos_ennemie) {
        int range = (int) (this.board.getSize() * 0.2);
        int distance = (int) Math.sqrt(Math.pow(pos_warrior.getX() - pos_ennemie.getX(), 2) + Math.pow(pos_warrior.getY() - pos_ennemie.getY(), 2));
        if (distance <= range) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Method to check if a position is in range of an army
     */
    public boolean isInRangeOfArmy(Player player, Position pos_army, Position pos_ennemie) {
        int range = (int) (this.board.getSize() * 0.4);
        int distance = (int) Math.sqrt(Math.pow(pos_army.getX() - pos_ennemie.getX(), 2) + Math.pow(pos_army.getY() - pos_ennemie.getY(), 2));
        if (distance <= range) {
            return true;
        } else {
            return false;
        }
    }

}
