package game;

import java.util.*;

import game_util.*;

/**
 * class to represent the Ares game
 */
public class Ares extends Game {

    protected Board board;
    protected int nbPlayers;
    protected Player[] players;
    /** 
     * The constructor of the Ares game
     */
    public Ares(int size, int nbPlayers){
        super(size, nbPlayers);
    }


    public void playATurn(Player player, int n){
        // Afficher le tour 
        // Recolter les resources de chaque joueurs et les afficher
        // Afficher le joueur qui va jouer
        // Afficher les actions possibles
        // afficher les resultats ainsi que le joueur suivant
        System.out.println("###   Tour " + n + "   ###");
        for (int i = 0; i < this.nbPlayers; i ++){
            this.players[i].harvest(); // En gros, faut faire une méthode harvest dans player pour recolter les ressources des batiments et faire une dans batiments pour prendre en compte les multiplicateurs
        }

    }  
    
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

    //TODO: Implement this method
    public void calculateScore(String objective){
        switch (objective) {
            case "Conquérir " + conquestGoal + " cases":
                // insérer code 
                break;
            case "Construire 3 bâtiments":
                // insérer code
                break;
            case "Capturer 1 île":
                // insérer code
                break;
            case "Avoir 20 guerriers installés":
                // insérer code
                break;
            default:
                throw new AssertionError();
        }
        for (int i = 0; i < this.nbPlayers; i++){
            Player player = this.players[i];

        }
    }
}
