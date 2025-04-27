package game_util.actions;

import game_util.*;
import game_util.resource.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class BuySecretWeaponActionTest {

    private BuySecretWeaponAction action;
    private Player player;
    private Board board;

    @BeforeEach
    public void setup() {
        action = new BuySecretWeaponAction();
        player = new Player("TestPlayer");
        board = new Board(5,5);
    }

    @Test
    public void testCanBeExecutedWithEnoughResources() {
        Ore ore = new Ore();
        Wood wood = new Wood();
        Wheat wheat = new Wheat();
        player.addResource(ore, 100);
        assertEquals(100, player.getQuantityOfResource(ore)); //getAllResources().get(ore));
        player.addResource(wood, 100);
        assertEquals(100, player.getQuantityOfResource(wood)); //getAllResources().get(wood));
        player.addResource(wheat, 100);
        assertEquals(100, player.getQuantityOfResource(wheat)); //getAllResources().get(wheat));

        assertTrue(action.canBeExecuted(player, board));
    }

    @Test
    public void testCanBeExecutedWithoutEnoughResources() {
        player.addResource(new Ore(), 4); // Pas assez de minerai
        player.addResource(new Wood(), 3);
        player.addResource(new Wheat(), 2);

        assertFalse(action.canBeExecuted(player, board));
    }

    @Test
    public void testCanBeExecutedAtAlwaysTrue() {
        Position pos = new Position(2, 2);
        assertTrue(action.canBeExecutedAt(board, pos, player));
    }

    @Test
    public void testExecuteSuccess() {
        player.addResource(new Ore(), 5);
        player.addResource(new Wood(), 3);
        player.addResource(new Wheat(), 2);

        action.execute(board, player, null);

        assertEquals(1, player.getAllResources().getOrDefault(new SecretWeapon(), 1));
        assertEquals(0, player.getAllResources().getOrDefault(new Ore(), 0));
        assertEquals(0, player.getAllResources().getOrDefault(new Wood(), 0));
        assertEquals(0, player.getAllResources().getOrDefault(new Wheat(), 0));
    }

    @Test
    public void testExecuteFailureDueToResources() {
        player.addResource(new Ore(), 4); // Pas assez de minerai
        player.addResource(new Wood(), 3);
        player.addResource(new Wheat(), 2);

        action.execute(board, player, null);

        assertEquals(0, player.getAllResources().getOrDefault(new SecretWeapon(), 0));
        assertEquals(4, player.getAllResources().getOrDefault(new Ore(), 4));
        assertEquals(3, player.getAllResources().getOrDefault(new Wood(), 3));
        assertEquals(2, player.getAllResources().getOrDefault(new Wheat(), 2));
    }

    @Test
    public void testToString() {
        assertEquals("Acheter une arme secrète (5 minerais, 3 bois, 2 blé)", action.toString());
    }
}
