package game;

import game_util.Board;
import game_util.Player;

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
}
