package game_util.tile.terrestre;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.io.*;

import game_util.resource.*;
import game_util.tile.*;
import game_util.*;
import game_util.building.*;

public class PastureTest {

    private Resource sheep;
    private Tile pasture;
    private Player player;
    private Army army;
    private ByteArrayOutputStream outContent;

    @BeforeEach
    public void before() {
        sheep = new Sheep();
        pasture = new Pasture();
        army = new Army();
        player = new Player("player");
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    /**
     * Tests if a Pasture instance is correctly initialized.
     * Verifies the default name, resource, owner, and building values.
     */
    @Test
    public void testPastureConstructor() {
        assertEquals("Pasture", pasture.getName());
        assertEquals(sheep, pasture.getResource()); // Comparaison directe des objets
        assertNull(pasture.getOwner());
        assertNull(pasture.getBuilding());
    }

    @Test
    public void testGetName() {
        assertEquals("Pasture", pasture.getName());
    }

    @Test
    public void testGetResource() {
        assertEquals(sheep, pasture.getResource());
    }

    @Test
    public void testGetOwner() {
        assertNull(pasture.getOwner());
        pasture.setOwner(player);
        assertEquals(player, pasture.getOwner());
    }

    @Test
    public void testGetBuilding() {
        assertNull(pasture.getBuilding());
        pasture.setBuilding(army);
        assertEquals(army, pasture.getBuilding());
    }

    /**
     * Tests if a Pasture tile is displayed correctly.
     * Ensures displayTile() prints "Pa".
     */
    @Test
    public void testDisplayTile() {
        pasture.displayTile();
        assertEquals("Pa", outContent.toString().trim());
    }
}
