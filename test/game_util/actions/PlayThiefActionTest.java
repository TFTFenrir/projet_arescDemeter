package game_util.actions;

import game_util.*;
import game_util.resource.*;
import game_util.tile.terrestre.Field;
import game.Demeter;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class PlayThiefActionTest {

    // TODO

    private PlayThiefAction action;
    private Player player;
    private Player victim;
    private Board board;
    private Demeter demeter;
    private int witdth;
    private int height;

    @BeforeEach
    public void before() {
        action = new PlayThiefAction();
        player = new Player("ThiefPlayer");
        victim = new Player("VictimPlayer");
        witdth = 5;
        height = 5;
        demeter = new Demeter(witdth, height, 2, 2);
        board = new Board(witdth, height);

        player.addResource(new Thief(), 1);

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
    public void testExecuteNoResourcesToSteal() {
        victim.clearAllResources(); // Suppression de toutes les ressources du joueur victime
    
        // Simulation de l'entrée utilisateur : il va taper "Ore"
        String simulatedUserInput = "Ore\n"; 
        System.setIn(new java.io.ByteArrayInputStream(simulatedUserInput.getBytes()));
    
        // Exécute l'action
        assertEquals(0,victim.getQuantityOfResource(new Ore()));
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
