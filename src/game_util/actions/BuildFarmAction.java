package game_util.actions;
import game_util.building.*;
import game_util.Player;
import game_util.Board;

import game_util.building.Farm;

public class BuildFarmAction implements Actions {
    private Farm farm = new Farm();

    @Override
    public boolean isPossible(Player player) {
        // Ensure the method signature matches the Actions interface
        return farm.canBuild(player);
    }

    @Override
    public boolean execute(Player player) {
        if (isPossible(player)) {
            Board.buildFarm(player);
            return true;
        }
        return false;
    }

    @Override
    public void display() {
        System.out.println("BuildFarmAction: Build a farm if possible.");
    }
}