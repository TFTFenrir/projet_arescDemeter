package game_util.actions;

import game_util.*;
import game_util.resource.*;
import org.junit.jupiter.api.*;
import game.Demeter;

import game.Demeter;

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
    private Demeter demeter;
    private int nbThiefs;
    private int width = 5; // Assuming a default width for the board
    private int height = 5; // Assuming a default height for the board
    private int nbPlayers = 2; // Assuming a default number of players

    @BeforeEach
    public void setup() {
        action = new BuyThiefAction();
        player = new Player("TestPlayer");  
        ore = new Ore();
        wood = new Wood();
        wheat = new Wheat();
        nbThiefs = 2; // Assuming we want to test with 2 thieves
        demeter = new Demeter(width, height, nbPlayers, nbThiefs);
        this.board = new Board(width, height);
        this.board.generateBoard();
        action.setNbThiefs(nbThiefs);
    }

    @Test
    public void testCanBeExecutedWithEnoughResources() {
        player.addResource(ore, 1);
        player.addResource(wood, 1);
        player.addResource(wheat, 1);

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
    public void testExecuteFailureDueToResources() {
        player.clearAllResources(); // Clear all resources to simulate failure

        action.execute(board, player, null);

        assertEquals(0, player.getAllResources().getOrDefault(new Thief(), 0));
        assertEquals(0, player.getAllResources().getOrDefault(new Ore(), 0));
        assertEquals(0, player.getAllResources().getOrDefault(new Wood(), 0));
        assertEquals(0, player.getAllResources().getOrDefault(new Wheat(), 0));
    }

    @Test
    public void testToString() {
        assertEquals("Acheter un voleur (1 ore, 1 bois, 1  wheat)", action.toString());
    }
}
