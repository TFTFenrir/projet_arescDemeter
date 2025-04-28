package game_util.tile.terrestre;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.io.*;

import game_util.resource.*;
import game_util.tile.*;
import game_util.*;
import game_util.building.*;

public class MountainTest {

    private Resource ore;
    private Tile mountain;
    private Player player;
    private Army army;
    private ByteArrayOutputStream outContent;

    @BeforeEach
    public void before() {
        ore = new Ore();
        mountain = new Mountain();
        army = new Army();
        player = new Player("player");
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    /**
     * Tests if a Mountain instance is correctly initialized.
     * Verifies the default name, resource, owner, and building values.
     */
    @Test
    public void testMountainConstructor() {
        assertEquals("Mountain", mountain.getName());
        assertEquals(ore, mountain.getResource()); // Comparaison directe des objets
        assertNull(mountain.getOwner());
        assertNull(mountain.getBuilding());
    }

    @Test
    public void testGetName() {
        assertEquals("Mountain", mountain.getName());
    }

    @Test
    public void testGetResource() {
        assertEquals(ore, mountain.getResource());
    }

    @Test
    public void testGetOwner() {
        assertNull(mountain.getOwner());
        mountain.setOwner(player);
        assertEquals(player, mountain.getOwner());
    }

    @Test
    public void testGetBuilding() {
        assertNull(mountain.getBuilding());
        mountain.setBuilding(army);
        assertEquals(army, mountain.getBuilding());
    }

    /**
     * Tests if a Mountain tile is displayed correctly.
     * Ensures displayTile() prints "Mo".
     */
    @Test
    public void testDisplayTile() {
        mountain.displayTile();
        assertEquals("Mo", outContent.toString().trim());
    }
}
