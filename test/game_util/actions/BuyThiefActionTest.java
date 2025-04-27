package game_util.actions;

import game_util.*;
import game_util.resource.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class BuyThiefActionTest {

    //TODO

    private BuyThiefAction action;
    private Player player;
    private Board board;
    private Ore ore;
    private Wood wood;
    private Wheat wheat;
    private Thief thief;

    @BeforeEach
    public void setup() {
        action = new BuyThiefAction();
        player = new Player("TestPlayer");
        board = new Board(5,5);
        ore = new Ore();
        wood = new Wood();
        wheat = new Wheat();
        thief = new Thief();
    }

    @Test
    public void testCanBeExecutedWithEnoughResources() {
        player.addResource(ore, 1);
        player.addResource(wood, 1);
        player.addResource(wheat, 1);
        player.addResource(thief, 1); // Ajout d'un voleur pour le test

        assertTrue(action.canBeExecuted(player, board));
    }

    @Test
    public void testCanBeExecutedWithoutEnoughResources() {
        player.addResource(new Ore(), 0); // Pas assez de minerai
        player.addResource(new Wood(), 1);
        player.addResource(new Wheat(), 1);

        assertFalse(action.canBeExecuted(player, board));
    }

    @Test
    public void testCanBeExecutedAtAlwaysTrue() {
        Position pos = new Position(2, 2);
        assertTrue(action.canBeExecutedAt(board, pos, player));
    }

    @Test
    public void testExecuteSuccess() {
        player.addResource(new Ore(), 1);
        player.addResource(new Wood(), 1);
        player.addResource(new Wheat(), 1);

        action.execute(board, player, null);

        assertEquals(1, player.getAllResources().getOrDefault(new Thief(), 0));
        assertEquals(0, player.getAllResources().getOrDefault(new Ore(), 0));
        assertEquals(0, player.getAllResources().getOrDefault(new Wood(), 0));
        assertEquals(0, player.getAllResources().getOrDefault(new Wheat(), 0));
    }

    @Test
    public void testExecuteFailureDueToResources() {
        player.addResource(new Ore(), 0); // Pas assez de minerai
        player.addResource(new Wood(), 1);
        player.addResource(new Wheat(), 1);

        action.execute(board, player, null);

        assertEquals(0, player.getAllResources().getOrDefault(new Thief(), 0));
        assertEquals(0, player.getAllResources().getOrDefault(new Ore(), 0));
        assertEquals(1, player.getAllResources().getOrDefault(new Wood(), 1));
        assertEquals(1, player.getAllResources().getOrDefault(new Wheat(), 1));
    }

    @Test
    public void testToString() {
        assertEquals("Acheter un voleur (1 ore, 1 bois, 1  wheat)", action.toString());
    }
}
