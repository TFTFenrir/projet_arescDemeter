package game_util.actions;

import game_util.*;
import game_util.building.*;
import game_util.resource.*;
import game_util.tile.terrestre.*;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.io.*;

public class BuildCampActionTest {

    BuildCampAction action;
    Board board;
    Player player;
    Position pos;
    Wood wood;
    Ore ore;
    Army army;
    Camp camp;

    @BeforeEach
    public void before() {
        action = new BuildCampAction();
        board = new Board(3);
        player = new Player("player1");
        pos = new Position(1, 1);
        wood = new Wood();
        ore = new Ore();
        army = new Army();
        camp = new Camp();

        board.putTile(pos, new Field()); // on met une case constructible
        board.setTileBuilding(pos, army); // on met une armée
        board.setTileOwner(pos, player);  // on attribue la case au joueur
    }

    @Test
    public void testCanBeExecuted() {
        player.addResource(wood, 2);
        player.addResource(ore, 3);
        player.addBuilding(army, 1);
        assertTrue(action.canBeExecuted(player));
    }

    @Test
    public void testCanBeExecutedNotEnoughResources() {
        player.addResource(wood, 1); // pas assez de bois
        player.addResource(ore, 3);
        player.addBuilding(army, 1);
        assertFalse(action.canBeExecuted(player));
    }

    @Test
    public void testCanBeExecutedNotEnoughOre() {
        player.addResource(wood, 2);
        player.addResource(ore, 2); // pas assez de minerai
        player.addBuilding(army, 1);
        assertFalse(action.canBeExecuted(player));
    }

    @Test
    public void testCanBeExecutedNoArmy() {
        player.addResource(wood, 2);
        player.addResource(ore, 3);
        // pas d'armée
        assertFalse(action.canBeExecuted(player));
    }

    @Test
    public void testCanBeExecutedAt() {
        assertTrue(action.canBeExecutedAt(board, pos, player));
    }

    @Test
    public void testCanBeExecutedAtWrongOwner() {
        board.setTileOwner(pos, new Player("other"));
        assertFalse(action.canBeExecutedAt(board, pos, player));
    }

    @Test
    public void testCanBeExecutedAtNoArmy() {
        board.setTileBuilding(pos, camp); // il faut une armée, pas un camp
        assertFalse(action.canBeExecutedAt(board, pos, player));
    }

    @Test
    public void testExecuteSuccess() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));

        player.addResource(ore, 3);
        player.addResource(wood, 2);

        action.execute(board, player, pos);

        System.setOut(originalOut);
        assertEquals("player1 a amélioré son armée en camp à la position (1, 1)", outContent.toString().trim());
    }

    @Test
    public void testExecuteFail() {
        // pas de ressources
        player.addResource(wood, 1);
        player.addResource(ore, 2);

        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));

        action.execute(board, player, pos);

        System.setOut(originalOut);

        String output = outContent.toString();
        assertTrue(output.contains("Impossible d'améliorer l'armée en camp à la position " + pos));
    }

    @Test
    public void testToString() {
        assertEquals("Construire un camp (2 bois, 3 minerais)", action.toString());
    }
}
