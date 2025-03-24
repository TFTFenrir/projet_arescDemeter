package game_util.building;

import game_util.*;
import game_util.resource.*;
import game_util.tile.*;
import game_util.tile.aquatique.Aquatique;
import game_util.tile.terrestre.*;
import java.util.*;

/**
 * class to represent a port
 */
public class Port extends Building{

    public static final int nbMinSheepToBuildPort = 2;
    public static final int nbMinWoodToBuildPort = 1;

    /**
     * The constructor of the Port
     */
    public Port(){
        super(1,1,"Port");
    }

    /**
     * Verify if the player has two buildings on the same island
     * @param board the board of the game
     * @param player the player who wants to build the port
     * @return true if the player has two buildings on the same island, else false
     */
    public boolean hasTwoBuildingsOnSameIsland(Board board, Player player){
        List<List<Position>> islands = board.getIslands();
        for (List<Position> island : islands){
            int count = 0;
            for (Position pos : island){
                Tile tile = board.getTile(pos);
                if (tile.getBuilding() != null && tile.getOwner() == player){
                    count++;
                }
            }
            if (count >= 2){
                return true;
            }
        }
        return false;
    }

    /**
     * Verify if the player has two buildings on every islands that he owns 
     * The hasTwoBuildingsOnSameIsland function is used to verify if the player has two buildings on the same island and can be used here
     * @param board the board of the game
     * @param player the player who wants to build the port
     * @return true if the player has two buildings on every islands that he owns, else false
    */
    public boolean hasTwoBuildingsOnEveryIslands(Board board, Player player){
        List<List<Position>> islands = board.getIslands();
        for (List<Position> island : islands){
            boolean playerOwnsIsland = true;
            for (Position pos : island){
                Tile tile = board.getTile(pos);
                if (tile.getOwner() != player){
                    playerOwnsIsland = false;
                    break;
                }
            }
            if (playerOwnsIsland && !hasTwoBuildingsOnSameIsland(board, player)){
                return false;
            }
        }
        return true;
    }
    
    /**
     * Verify if the player already has a port on the board
     * @param board the board of the game
     * @param player the player who wants to build the port
     * @return true if the player already has a port on the board, else false
    */
    public boolean hasPort(Board board, Player player){
        for (int i = 0; i < board.getSize(); i++){
            for (int j = 0; j < board.getSize(); j++){
                Tile tile = board.getTile(new Position(i,j));
                if (tile != null && tile.getBuilding() instanceof Port && tile.getOwner() == player){
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Verify if the player can build a port on an island
     * If the player owns the island, he can build a port 
     * If he doesn't, he must have two buildings on every islands that he owns and a port on an island that he owns
     * An island is a group of tiles that are connected to each other, if the player owns a tile of the island, he owns the island
     * @param board the board of the game
     * @param player the player who wants to build the port
     * @return true if the player can build a port on an island, else false
     */
    public boolean canBuildPortOnIsland(Board board, Player player){
        List<List<Position>> islands = board.getIslands();
        for (List<Position> island : islands){
            for (Position pos : island){
                Tile tile = board.getTile(pos);
                if (tile.getOwner() == player){
                    return true;
                }
            }
        }
        return hasTwoBuildingsOnEveryIslands(board, player) && hasPort(board, player);
    }

    /**
     * verify if a player can build a port with his resources
     * @return true if the port can be build, else false
     */
    public boolean canBuildPortWithResources(Player player){
        Map<Resource, Integer> resources = player.getAllResources();
        boolean hasEnoughtWood = false;
        boolean hasEnoughtSheep = false ;
        for (Map.Entry<Resource, Integer> entry : resources.entrySet()){
            if (entry.getKey() instanceof Wood){
                hasEnoughtWood = entry.getValue() >= nbMinWoodToBuildPort;
            }
            if (entry.getKey() instanceof Sheep){
                hasEnoughtSheep = entry.getValue() >= nbMinSheepToBuildPort;
            }
        }
        return hasEnoughtWood && hasEnoughtSheep;
    }

    /**
     * Verify if there is an aquatic tile next to the position where the player wants to build the port
     * The function must check all 8 tiles around the position
     * @param board the board of the game
     * @param pos the position where the player wants to build the port
     * @return true if there is an aquatic tile next to the position, else false
     */
    public boolean isAquaticTileNextTo(Board board, Position pos){
        int x = pos.getX();
        int y = pos.getY();
        for (int i = x-1; i <= x+1; i++){
            for (int j = y-1; j <= y+1; j++){
                if (i >= 0 && i < board.getSize() && j >= 0 && j < board.getSize()){
                    if (board.getTile(new Position(i,j)) instanceof Aquatique){
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /**
     * verify if a player can build a port at a specific position
     * @param board the board of the game
     * @param pos the position where the player wants to build the port
     * @return true if the port can be build, else false
     */
    public boolean canBuildAt(Board board, Position pos) {
        return ((board.getTile(pos) instanceof Terrestrial) && board.getTile(pos).getOwner() == null);
    }

    /**
     * Verify if a player can build a port
     * @param board the board of the game
     * @param player the player who wants to build the port
     * @param pos the position where the player wants to build the port
     * @return true if the player can build a port, else false
     */
    public boolean canBuild(Board board, Player player, Position pos){
        return canBuildPortOnIsland(board, player) && canBuildPortWithResources(player) && isAquaticTileNextTo(board, pos) && canBuildAt(board, pos);
    }

    /**
     * verify if the player can build a port
     * @param player the player who wants to build the port
     * @return true if the player can build the port, else false
     */
    @Override
    public boolean canBuild(Player player) {
        throw new UnsupportedOperationException("Unimplemented method 'canBuild'");
    }

}
