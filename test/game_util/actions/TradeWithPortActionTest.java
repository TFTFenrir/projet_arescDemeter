package game_util.actions;

import game_util.*;
import game_util.building.Port;
import game_util.resource.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class TradeWithPortActionTest {

    private TradeWithPortAction action;
    private Player player;
    private Board board;

    @BeforeEach
    public void setup() {
        action = new TradeWithPortAction();
        player = new Player("TestPlayer");
        board = new Board(5);

        // Ajout d'un port au joueur
        Port port = new Port();
        player.addBuilding(port, 1);
    }

    @Test
    public void testCanBeExecutedWithEnoughResources() {
        player.addResource(new Wood(), 3); // Ajout de ressources suffisantes
        assertTrue(action.canBeExecuted(player));
    }

    @Test
    public void testCanBeExecutedWithoutEnoughResources() {
        player.addResource(new Wood(), 1); // Pas assez de ressources
        assertFalse(action.canBeExecuted(player));
    }

    @Test
    public void testCanBeExecutedAtAlwaysTrue() {
        Position pos = new Position(2, 2);
        assertTrue(action.canBeExecutedAt(board, pos, player));
    }

    @Test
    public void testToString() {
        assertEquals("Échanger avec un port", action.toString());
    }
}
