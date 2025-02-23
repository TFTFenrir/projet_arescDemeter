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
    * Verifies if a player can build a port at a specific position
    * To do so, the tile must be next to the sea, the player must have the necessary resources
    * and the player has two buildings on all the tiles he owns.
    * @param board the game board
    * @param player the player who wants to build the port
    * @param pos the position where the player wants to build the port
    * @return true if the port can be built, otherwise false
     */
    public boolean canBuildPort	(Board board, Player player, Position pos) {
        if (canBuildAt(board, pos)) {
            if (canBuildPortWithResources(player)) {
                return is2BatimentsOnAllTiles(board, player);
            }
        }
        return false;
    }

    /**
     * verify if a player can build a port at a specific position
     * To do so, the tile must be next to an aquatic tile, on a terrestrial tile, and tile tile must not have a building
     * @param board the game board
     * @param pos the position where the player wants to build the port
     * @return true if the port can be built, otherwise false
     */
    public boolean canBuildAt(Board board, Position pos){
        Tile tile = board.getTile(pos);
        if (tile instanceof Terrestrial){
            if (tile.getBuilding() == null){
                //TODO : Vérifier les tuiles autour de celle où on veut construire le port
                //TODO : Vérifier que la tuile est bien à côté de l'eau
                return true;
            }
        }
        return false;  
}
}
