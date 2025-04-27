package game_util.actions;

import game_util.*;
import game_util.building.Farm;
import game_util.resource.*;
import game_util.tile.terrestre.*;
import game_util.tile.aquatique.Sea;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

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
        assertTrue(action.canBeExecutedAt(board, position, player));
    }

    @Test
    public void testExecute() {
        player.addResource(new Wood(), 1);
        player.addResource(new Ore(), 1);
        action.execute(board, player, position);
        assertTrue(board.getTile(position).getBuilding() instanceof Farm);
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
