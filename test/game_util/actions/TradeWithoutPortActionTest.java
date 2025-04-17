package game_util.actions;

import game_util.*;
import game_util.resource.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class TradeWithoutPortActionTest {

    private TradeWithoutPortAction action;
    private Player player;
    private Board board;

    @BeforeEach
    public void before() {
        action = new TradeWithoutPortAction();
        player = new Player("TestPlayer");
        board = new Board(5);
    }

    @Test
    public void testCanBeExecutedWithEnoughResources() {
        player.addResource(new Wood(), 4); // Ajout de ressources suffisantes
        assertTrue(action.canBeExecuted(player));
    }

    @Test
    public void testCanBeExecutedWithoutEnoughResources() {
        player.addResource(new Wood(), 2); // Pas assez de ressources
        assertFalse(action.canBeExecuted(player));
    }

    @Test
    public void testCanBeExecutedAtAlwaysTrue() {
        Position pos = new Position(2, 2);
        assertTrue(action.canBeExecutedAt(board, pos, player));
    }


    @Test
    public void testToString() {
        assertEquals("Échanger sans port", action.toString());
    }
}
