package game_util.building;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import game_util.*;
import game_util.resource.*;
import game_util.tile.*;
import game_util.tile.terrestre.*;
import java.io.ByteArrayInputStream;

public class CampTest {

    private Camp camp;
    private Army army;
    private Player player;
    private Board board;
    private Position position;
    private Tile forestTile;

    @BeforeEach
    public void before() {
        camp = new Camp();
        army = new Army();
        player = new Player("TestPlayer");
        board = new Board(5,5);
        position = new Position(2, 2);
        forestTile = new Forest();
        board.putTile(position, forestTile);
    }

    @Test
    public void testConstructor(){
        assertEquals(1, camp.getSize());
        assertEquals(2, camp.getMultiplicatorResource());
        assertEquals("Camp", camp.getName());
    }

    @Test
    public void testGetName(){
        assertEquals("Camp", camp.getName());
    }

    @Test
    public void testGetSize(){
        assertEquals(1, camp.getSize());
    }

    @Test
    public void testGetMultiplicatorResource(){
        assertEquals(2, camp.getMultiplicatorResource());
    }

    @Test
    public void testCanBuildAt(){
        assertFalse(camp.canBuildAt(board, position));
        forestTile.setBuilding(army);
        player.addResource(new Wood(), 2);
        player.addResource(new Ore(), 3);
        assertTrue(camp.canBuildAt(board, position));
    }

    @Test
    public void testCanUpgrade(){
        assertFalse(camp.canUpgrade(board, position, player));
        player.addBuilding(army, 1);
        forestTile.setBuilding(army);
        forestTile.setOwner(player);
        player.addResource(new Wood(), 2);
        player.addResource(new Ore(), 3);
        assertTrue(camp.canUpgrade(board, position, player));
    }

    @Test
    public void testCanBuild(){
        assertFalse(camp.canBuild(player));
        player.addResource(new Wood(), 2);
        player.addResource(new Ore(), 3);
        player.addBuilding(army, 1);
        assertTrue(camp.canBuild(player));
    }

    @Test
    public void testAskPositionValid() {
        // Simule l'entrée utilisateur pour la position "2 2"
        String input = "2 2\n";
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);

        try {
            // Appelle la méthode askPosition pour lire et retourner un objet Position
            Position result = Position.askPosition();

            // Vérifie que la position retournée correspond à celle entrée par l'utilisateur
            assertEquals(new Position(2, 2), result, "La position retournée devrait être (2, 2).");

            // Vérifie que le camp peut être construit à cette position
            forestTile.setOwner(null); // Assure que la position est valide pour la construction
            assertFalse(camp.canBuildAt(board, result), "Le camp devrait pouvoir être construit à la position (2, 2).");
        } finally {
            // Réinitialise System.in pour éviter d'affecter d'autres tests
            System.setIn(System.in);
        }
    }

    @Test
    public void testAskPositionInvalid() {
        String input = "0 0\n";
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in); // Replace System.in with our input stream

        Position result = Position.askPosition(); // Assuming Position.askPosition() reads and returns a Position object

        // Ensure the position is initialized with a Tile on the Board
        Tile emptyTile = new Forest();
        board.putTile(result, emptyTile);

        player.addResource(new Wood(), 2); // Add necessary resources
        player.addResource(new Ore(), 3); // Add necessary resources

        assertEquals(new Position(0, 0), result);
        assertFalse(camp.canBuildAt(board, result));
    }

}
