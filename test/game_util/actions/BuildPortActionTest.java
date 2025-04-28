package game_util.actions;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import game_util.*;
import game_util.building.*;
import game_util.resource.*;
import game_util.tile.aquatique.*;
import game_util.tile.terrestre.*;

public class BuildPortActionTest {

    //TODO
    private BuildPortAction action;
    private Board board;
    private Player player;
    private Position pos;
    private Wood wood;
    private Sheep sheep;
    private Forest forest;
    private Mountain mountain;
    private Pasture pasture;
    private Sea sea;
    private Army army;
    private Farm farm;
    private Port port;

    @BeforeEach
    public void before(){
        action = new BuildPortAction();
        board = new Board(5,5);
        player = new Player("TestPlayer");
        pos = new Position(2, 2);
        wood = new Wood();
        sheep = new Sheep();
        forest = new Forest();
        mountain = new Mountain();
        pasture = new Pasture();
        sea = new Sea();
        army = new Army();
        farm = new Farm();
        port = new Port();
    }


    @Test
    public void testCanBeExecuted() {
        player.addResource(wood, 1);
        player.addResource(sheep, 2);
        assertTrue(action.canBeExecuted(player, board));
    }

    @Test
    public void testCannotBeExecutedDueToLackOfResources() {
        player.addResource(wood, 0); // Pas assez de bois
        player.addResource(sheep, 2); // Assez de moutons
        assertFalse(action.canBeExecuted(player, board));
    }

    @Test
    public void testCanBeExecutedAt() {
        // Création de position
        Position pos1 = new Position(0, 0);
        Position pos2 = new Position(1, 0);
        Position pos3 = new Position(2, 0);
        Position pos4 = new Position(0, 1);
        Position pos5 = new Position(1, 1);
        Position pos6 = new Position(2, 1);
        Position pos7 = new Position(0, 2);
        Position pos8 = new Position(1, 2);
        Position pos9 = new Position(2, 2);

        // Attribution des tuiles
        board.putTile(pos1, forest);
        board.putTile(pos2, mountain);
        board.putTile(pos3, sea);
        board.putTile(pos4, pasture);
        board.putTile(pos5, forest);
        board.putTile(pos6, sea);
        board.putTile(pos7, sea);
        board.putTile(pos8, sea);
        board.putTile(pos9, sea);

        // Attribution du joueur
        board.setTileOwner(pos1, player);
        board.setTileOwner(pos2, player);
        board.setTileOwner(pos4, player);
        board.setTileOwner(pos5, null);

        // Attribution du bâtiment
        board.setTileBuilding(pos1, army);
        board.setTileBuilding(pos2, farm);
        

        // Vérification des conditions
        assertTrue(action.canBeExecutedAt(board, pos5, player)); // Peut construire un port
        assertFalse(action.canBeExecutedAt(board, pos1, player)); // Ne peut pas construire un port
        }
        

    @Test
    public void testExecute() {

        // Création de position
        Position pos1 = new Position(0, 0);
        Position pos2 = new Position(1, 0);
        Position pos3 = new Position(2, 0);
        Position pos4 = new Position(0, 1);
        Position pos5 = new Position(1, 1);
        Position pos6 = new Position(2, 1);
        Position pos7 = new Position(0, 2);
        Position pos8 = new Position(1, 2);
        Position pos9 = new Position(2, 2);

        // Attribution des tuiles
        board.putTile(pos1, forest);
        board.putTile(pos2, mountain);
        board.putTile(pos3, sea);
        board.putTile(pos4, pasture);
        board.putTile(pos5, forest);
        board.putTile(pos6, sea);
        board.putTile(pos7, sea);
        board.putTile(pos8, sea);
        board.putTile(pos9, sea);

        // Attribution du joueur
        board.setTileOwner(pos1, player);
        board.setTileOwner(pos2, player);
        board.setTileOwner(pos4, player);
        board.setTileOwner(pos5, null);

        // Attribution du bâtiment
        board.setTileBuilding(pos1, army);
        board.setTileBuilding(pos2, farm);
        
        // Ajout des ressources nécessaires
        player.addResource(wood, 1);
        player.addResource(sheep, 2);

        // Vérification des ressources avant l'exécution
        assertEquals(1, player.getQuantityOfResource(wood));
        assertEquals(2, player.getQuantityOfResource(sheep));

        // Vérification des conditions
        assertTrue(action.canBeExecutedAt(board, pos5, player)); // Peut construire un port

        action.execute(board, player, pos5); // Exécution de l'action

        // Vérifie que les ressources ont été consommées
        assertEquals(0, player.getQuantityOfResource(sheep));
        assertEquals(0, player.getQuantityOfResource(wood));
        
        // Vérifie que le port a été construit
        assertEquals(board.getTile(pos5).getBuilding().toString(), "Port");
    }
}
