package game_util.actions;

import game_util.*;
import game_util.building.Army;
import game_util.resource.*;
import game_util.tile.terrestre.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class BuildArmyActionTest {

    private BuildArmyAction action;
    private Player player;
    private Board board;
    private Position position;

    @BeforeEach
    public void setup() {
        action = new BuildArmyAction();
        player = new Player("TestPlayer");
        board = new Board(5);
        position = new Position(2, 2);
        board.putTile(position, new Field());
    }

    @Test
    public void testCanBeExecuted() {
        player.addResource(new Warrior(), 1);
        player.addResource(new Wood(), 1);
        player.addResource(new Wheat(), 1);
        player.addResource(new Sheep(), 1);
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
        player.addResource(new Warrior(), 1);
        player.addResource(new Wood(), 1);
        player.addResource(new Wheat(), 1);
        player.addResource(new Sheep(), 1);
        action.execute(board, player, position);
        assertTrue(board.getTile(position).getBuilding() instanceof Army);
    }
}
