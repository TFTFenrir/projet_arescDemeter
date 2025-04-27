package game_util.actions;

import java.util.Scanner;

import game_util.*;
import game_util.building.Port;
import game_util.resource.*;
import game_util.tile.terrestre.Terrestrial;

/**
 * action to build a port
 */
public class BuildPortAction implements Actions {

    public static final int nbMinSheepToBuildPort = 2;
    public static final int nbMinWoodToBuildPort = 1;

    /**
     * check if the action is possible
     * @param player the player who wants to do the action
     * @return true if the action is possible, false otherwise
     */
    public boolean canBeExecuted(Player player,Board board) {
        return player.hasResource(new Wood(), nbMinWoodToBuildPort) &&
               player.hasResource(new Sheep(), nbMinSheepToBuildPort);
    }

    /**
     * check if the player can do the action at a position given
     * @param board the board of the game
     * @param pos the position where the action will be done
     * @param player the player who wants to do the action
     * @return true if the action is possible, false otherwise
     */
    public boolean canBeExecutedAt(Board board, Position pos, Player player) {
        Port port = new Port();
        return ((board.getTile(pos) instanceof Terrestrial) && board.getTile(pos).getOwner() == null) && 
               port.isAquaticTileNextTo(board, pos) && 
               port.canBuildPortOnIsland(board, player, pos);
    }

    /**
     * build a port
     * @param board the board of the game
     * @param player the player who wants to do the action
     * @param pos the position where the action will be done
     */
    public void execute(Board board, Player player, Position pos) {
        Port port = new Port();
        Position position = pos;
        Scanner scanner = new Scanner(System.in);
        do {
            if (!canBeExecuted(player, board) || !canBeExecutedAt(board, position, player)) {
                System.out.println("Position invalide pour construire un port. Veuillez choisir une autre position.");
                int x = scanner.nextInt();
                int y = scanner.nextInt();
                position = new Position(x, y);
            }
        } while (!canBeExecuted(player, board) || !canBeExecutedAt(board, pos, player));

        player.removeResource(new Sheep(), 2);
        player.removeResource(new Wood(), 1);
        board.setTileOwner(pos, player);
        board.setTileBuilding(pos, port);
        player.addBuilding(port, 1);
        System.out.println(player.getName() + " a construit un port à la position " + pos);
        scanner.close(); // Close the scanner to avoid resource leaks
    }

    /**
     * display the action
     */
    public String toString() {
        return ("Construire un port (1 wood, 2 Sheep)");
    }
}

