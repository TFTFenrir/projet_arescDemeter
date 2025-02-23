package game_util.building;

import java.util.*;

import game_util.*;
import game_util.resource.*;
import game_util.tile.*;
import game_util.tile.aquatique.Aquatique;
import game_util.tile.terrestre.*;

/**
 * class to represent a port
 */
public class Port extends Building{

    /**
     * The constructor of the Port
     */
    public Port(){
        super(1,3,"Port");
    }

    /**
     * verify if there is 2 batiment on all tiles to build a port
     * @param player the player who want to build the port
     * @return true if the port can be build, else false
     */
    public boolean is2BatimentsOnAllTiles(Board board, Player player){
        for (int i = 0; i < board.getSize(); i++){
            for (int j = 0; j < board.getSize(); j++){
                Tile tile = board.getTile(new Position(i,j));
                if (tile.getOwner() == player){
                    if ((tile.getBuilding() != null)){
                        //TODO: il faut verifier que 2 batiment sont sur la tuile, or dans tile il est indiqué 
                        // que un seul batiment est associé, comment faire ?
                        return false;
                    }
                }
                else{
                    continue;
                }
            }
        }
        return true;
    }

    /**
     * verify if a player can build a port with his resources
     * @return true if the port can be build, else false
     */
    public boolean canBuildPortWithResources(Player player){
        Map<Resource, Integer> resources = player.getAllResources();
        Wood wood = new Wood();
        Sheep sheep = new Sheep();
        if (resources.containsKey(wood) && resources.containsKey(sheep) && resources.get(wood) >= 1 && resources.get(sheep) >= 2){
            return true;
        }
        else {
            return false;
        }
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
     * verify if a player can build a port
     */
    public boolean canBuild(Board board, Player player, Position pos){
        return (is2BatimentsOnAllTiles(board, player) && canBuildPortWithResources(player) && isAquaticTileNextTo(board, pos) && canBuildAt(board, pos));
    }



    
}
