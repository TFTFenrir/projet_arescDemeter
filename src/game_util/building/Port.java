package game_util.building;

import java.util.Map;

import game_util.Board;
import game_util.Player;
import game_util.Position;
import game_util.resource.Resource;
import game_util.resource.Sheep;
import game_util.resource.Wood;
import game_util.tile.Tile;
import game_util.tile.terrestre.Terrestrial;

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
     * verify if a player can build a port
     */
    public boolean canBuild(Board board, Player player){
        //TODO
        //cette fonction doit vérifier que l'on veut construire sur une tuile
        //voisine de la mer, que le joueur à le ressources necessaires, que 
        //il y a 2 batiments sur toutes les tuiles du joueur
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



    
}
