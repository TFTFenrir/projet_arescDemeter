package game;

import game_util.Position;
import game_util.resource.Ore;
import game_util.resource.Resource;
import game_util.resource.Wood;
import game_util.resource.Wheat;
import game_util.resource.Resource;
import game_util.Player;
import game_util.Board;
import game_util.resource.Thief;

import java.util.Map;

import game_util.Player;

public class Demeter extends Game {

    protected int nbThiefs;


   /*Constructor */
    public Demeter(int size, int nbPlayers, int nbThiefs){
         super(size, nbPlayers);
         this.nbThiefs = nbThiefs;
    }
    /*Builds a farm at the given position */
    public void buildFarm(Player player, Position pos){
        this.board.buildFarm(player, pos);
    }

    public boolean canBuyThief(Player player) {
        if (this.nbThiefs > 0){
            Map<Resource, Integer> resources = player.getAllResources();
            boolean hasEnoughtOre = false;
            boolean hasEnoughtWood = false;
            boolean hasEnoughtWheat = false;
            for (Map.Entry<Resource, Integer> entry : resources.entrySet()){
                if (entry.getKey() instanceof Ore){
                    hasEnoughtOre = entry.getValue() >= 1;
                }
                if (entry.getKey() instanceof Wood){
                    hasEnoughtWood = entry.getValue() >= 1;
                }
                if (entry.getKey() instanceof Wheat){
                    hasEnoughtWheat = entry.getValue() >= 1;
                }
            }
            return hasEnoughtOre && hasEnoughtWood && hasEnoughtWheat;
        }
        return false;
    }

    public void buyThief(Player player){
        if (canBuyThief(player)){
            player.removeResource(new Ore(),1);
            player.removeResource(new Wood(),1);
            player.removeResource(new Wheat(),1);
            player.addResource(new Thief(), 1);
        }
    }

    public void useThief(Player player) {
        if (player.getAllResources().containsKey(new Thief())){
            player.removeResource(new Thief(), 1);
        }
    }

    /* Play a turn of the game */
    public void playATurn(Player player) {
        System.out.println("###   Tour " + n + "   ###");
        for (int i = 0; i < this.nbPlayers; i ++){
            this.players[i].harvest();
        }
        // Afficher le joueur qui va jouer
        System.out.println("C'est au tour de " + player.getName() + " de jouer");
        // Afficher les actions possibles (A faire)
}
}
