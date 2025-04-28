package game_util.actions;

import game_util.*;
import game_util.building.Farm;
import game_util.resource.*;
import game_util.tile.terrestre.*;
import game_util.tile.aquatique.Sea;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BuildFarmActionTest {

    private BuildFarmAction action;
    private Player player;
    private Board board;
    private Position position;

    @BeforeEach
    public void setup() {
        action = new BuildFarmAction();
        player = new Player("TestPlayer");
        board = new Board(5,5);
        position = new Position(2, 2);
        board.putTile(position, new Field());
    }

    @Test
    public void testCanBeExecuted() {
        player.addResource(new Wood(), 1);
        player.addResource(new Ore(), 1);
        assertTrue(action.canBeExecuted(player, board));
    }

    @Test
    public void testCannotBeExecutedDueToLackOfResources() {
        assertFalse(action.canBeExecuted(player, board));
    }

    @Test
    public void testCanBeExecutedAt() {
        // Arrange
        Position pos = new Position(1, 1);
        Terrestrial terrestrialTile = new Field(); // Use the correct constructor
        terrestrialTile.setOwner(null);

        Board board = new Board(5, 5); // Correct constructor with dimensions
        board.putTile(pos, terrestrialTile); // Correct method to set a tile

        // Simuler une île qui contient pos
        List<Position> island = new ArrayList<>();
        island.add(pos);
        board.addIsland(island); // Correct method to add islands

        Player player = new Player("TestPlayer");

        // Donner une autre case de l'île au joueur
        Position playerOwnedPos = new Position(1, 2);
        Terrestrial playerTile = new Field(); // Use the correct constructor
        playerTile.setOwner(player);
        board.putTile(playerOwnedPos, playerTile); // Correct method to set a tile

        island.add(playerOwnedPos);

        // Act & Assert
        assertTrue(action.canBeExecutedAt(board, pos, player));
    }

    

    @Test
    public void testExecute() {
        // Arrange
        Terrestrial terrestrialTile = new Field();
        Position pos = new Position(2, 2);
        Board board = new Board(5, 5);
        board.putTile(pos, terrestrialTile);
        terrestrialTile.setOwner(null);
    
        Player player = new Player("TestPlayer");
        player.addResource(new Wood(), 1);
        player.addResource(new Ore(), 1);
    
        // Act
        action.execute(board, player, pos);
    
        // Assert
        assertTrue(board.getTile(pos).getBuilding() instanceof Farm);
        assertEquals(player, board.getTile(pos).getOwner());
    }
    

    @Test
    public void testToString() {
    assertEquals("Construire une ferme (1 Wood, 1 Ore)", action.toString());
}
    
    @Test
    public void testCannotExecuteOnSea() {
        board.putTile(new Position(3, 3), new Sea());
        assertFalse(action.canBeExecutedAt(board, new Position(3, 3), player));
    }
    
    @Test
    public void testCannotExecuteOnOccupiedTile() {
        board.putTile(new Position(1, 1), new Field());
        board.getTile(new Position(1, 1)).setOwner(player);
        assertFalse(action.canBeExecutedAt(board, new Position(1, 1), player));
    }
}
