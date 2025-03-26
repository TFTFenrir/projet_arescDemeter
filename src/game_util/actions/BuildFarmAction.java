package game_util.actions;
import game_util.building.*;
import game_util.Player;
import game_util.Position;
import game_util.Board;

import game_util.building.Farm;

public class BuildFarmAction implements Actions {
    private Farm farm = new Farm();

    @Override
    public boolean isPossible(Player player) {
        return farm.canBuild(player);
    }

    @Override
    public void execute(Player player, Position pos) {
        if (isPossible(player)) {
            //Ajouter le plateau ici pour pouvoir appeler la méthode buildFarm
            board.buildFarm(player, pos);
            return;
        }
        return;
    }

    @Override
    public void display() {
        System.out.println("BuildFarmAction: Build a farm if possible.");
    }
}