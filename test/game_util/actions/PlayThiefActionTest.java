package game_util.actions;

import game_util.*;
import game_util.resource.*;
import game_util.tile.terrestre.Field;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class PlayThiefActionTest {

    // TODO

    private PlayThiefAction action;
    private Player player;
    private Player victim;
    private Board board;

    @BeforeEach
    public void before() {
        action = new PlayThiefAction();
        player = new Player("ThiefPlayer");
        victim = new Player("VictimPlayer");
        board = new Board(5,5);

        // Ajout de ressources au joueur victime
        victim.addResource(new Ore(), 3);
        victim.addResource(new Wood(), 2);
        victim.addResource(new Wheat(), 1);

        // Ajout des joueurs au plateau
        board.putTile(new Position(0, 0), new Field());
        board.setTileOwner(new Position(0, 0), victim);
    }

    @Test
    public void testCanBeExecuted() {
        assertTrue(action.canBeExecuted(player, board));
    }

    @Test
    public void testCanBeExecutedAtAlwaysTrue() {
        assertTrue(action.canBeExecutedAt(board, null, player));
    }

    @Test
    public void testExecuteStealsResources() {
        player.addResource(new Thief(), 1); // Ajout d'un voleur au joueur

        // Simule le vol de ressources
        action.execute(board, player, null);

        // Vérifie que des ressources ont été volées
        assertTrue(player.getQuantityOfResource(new Ore()) > 0 
                || player.getQuantityOfResource(new Wood()) > 0 
                || player.getQuantityOfResource(new Wheat()) > 0);

        // Vérifie que le voleur a été consommé
        assertEquals(0, player.getQuantityOfResource(new Thief()));
    }

    @Test
    public void testExecuteNoResourcesToSteal() {
        player.addResource(new Thief(), 1); // Ajout d'un voleur au joueur

        // Supprime toutes les ressources du joueur victime
        victim.removeResource(new Ore(), 3);
        victim.removeResource(new Wood(), 2);
        victim.removeResource(new Wheat(), 1);

        // Simule le vol de ressources
        action.execute(board, player, null);

        // Vérifie qu'aucune ressource n'a été volée
        assertEquals(0, player.getQuantityOfResource(new Ore()));
        assertEquals(0, player.getQuantityOfResource(new Wood()));
        assertEquals(0, player.getQuantityOfResource(new Wheat()));

        // Vérifie que le voleur a été consommé
        assertEquals(0, player.getQuantityOfResource(new Thief()));
    }

    @Test
    public void testToString() {
        assertEquals("Jouer un voleur", action.toString());
    }
}
