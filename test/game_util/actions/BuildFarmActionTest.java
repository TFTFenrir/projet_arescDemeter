package game_util.actions;

import game_util.*;
import game_util.building.Farm;
import game_util.resource.*;
import game_util.tile.terrestre.*;
import game_util.tile.aquatique.Sea;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

public class BuildFarmActionTest {

    private BuildFarmAction action;
    private Player player;
    private Board board;
    private Position position;
    private Position pos;
    private Position pos2;
    private Terrestrial terrestrialTile;
    private Terrestrial terrestrialTile2;

    @BeforeEach
    public void setup() {
        action = new BuildFarmAction();
        player = new Player("TestPlayer");
        board = new Board(5, 5);
        position = new Position(2, 2);
        pos = new Position(1, 1);
        pos2 = new Position(2, 2);
        terrestrialTile = new Field();
        terrestrialTile2 = new Field();

        board.putTile(position, new Field());
        board.putTile(pos, terrestrialTile);
        board.putTile(pos2, terrestrialTile2);
        terrestrialTile2.setOwner(player);
    }

    @Test
    public void testCanBeExecuted() {
        // Arrange
        player.addResource(new Wood(), 1);
        player.addResource(new Ore(), 1);

        // Ensure the player owns part of the island
        List<Position> island = new ArrayList<>();
        island.add(position);
        List<List<Position>> islands = new ArrayList<>();
        islands.add(island);
        Position ownedPos = new Position(0, 1);
        Terrestrial ownedTile = new Field();
        ownedTile.setOwner(player);
        board.putTile(ownedPos, ownedTile);
        island.add(ownedPos);

        // Act & Assert
        assertTrue(action.canBeExecuted(player, board));
    }

    @Test
    public void testCannotBeExecutedDueToLackOfResources() {
        assertFalse(action.canBeExecuted(player, board));
    }

    @Test
    public void testCanBeExecutedAt() {
        // Arrange
        player.addResource(new Wood(), 1);
        player.addResource(new Ore(), 1);

        Farm farm = new Farm();

        // Mock the behavior of canBuildFarmOnIsland to return true for this test
        assertTrue(farm.canBuildFarmOnIsland(board, player, pos), "canBuildFarmOnIsland should return true for this test");

        // Act & Assert
        assertTrue(board.getTile(pos) instanceof Terrestrial, "Tile at position should be terrestrial");
        assertNull(board.getTile(pos).getOwner(), "Tile at position should not have an owner");
        assertTrue(farm.canBuildFarmOnIsland(board, player, pos), "Farm should be buildable on the island");
    }

    @Test
    public void testExecute() {
        // Arrange
        List<Position> island = new ArrayList<>();
        island.add(position);
        List<List<Position>> islands = new ArrayList<>();
        islands.add(island);
        Position ownedPos = new Position(0, 1);
        Terrestrial ownedTile = new Field();
        ownedTile.setOwner(player);
        board.putTile(ownedPos, ownedTile);
        island.add(ownedPos);

        // Ensure the player has sufficient resources
        player.addResource(new Wood(), 1);
        player.addResource(new Ore(), 1);

        // Ensure the position is valid for building a farm
        assertTrue(action.canBeExecutedAt(board, pos, player), "La position 2,2 n'est pas valide pour construire une ferme");

        // Act
        action.execute(board, player, pos);

        // Assert
        assertTrue(board.getTile(pos).getBuilding() instanceof Farm, "L");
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
