package game_util.actions;

import game_util.*;
import game_util.building.*;
import game_util.resource.*;
import game_util.tile.terrestre.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class BuildCampActionTest {

    private BuildCampAction action;
    private Player player;
    private Board board;
    private Position position;

    @BeforeEach
    public void setup() {
        action = new BuildCampAction();
        player = new Player("TestPlayer");
        board = new Board(5);
        position = new Position(2, 2);
        board.putTile(position, new Field());
        Army army = new Army();
        board.setTileBuilding(position, army);
        board.setTileOwner(position, player);
    }

    @Test
    public void testCanBeExecuted() {
        player.addResource(new Wood(), 2);
        player.addResource(new Ore(), 3);
        player.addBuilding(new Army(), 1);
        assertTrue(action.canBeExecuted(player));
    }

    @Test
    public void testCannotBeExecutedDueToLackOfResources() {
        assertFalse(action.canBeExecuted(player));
    }

    @Test
    public void testCanBeExecutedAt() {
        assertTrue(action.canBeExecutedAt(board, position, player));
    }

    @Test
    public void testExecute() {
        player.addResource(new Wood(), 2);
        player.addResource(new Ore(), 3);
        player.addBuilding(new Army(), 1);
        action.execute(board, player, position);
        assertTrue(board.getTile(position).getBuilding() instanceof Camp);
    }
}
