package game_util.tile.terrestre;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.io.*;

import game_util.resource.*;
import game_util.tile.*;
import game_util.*;
import game_util.building.*;

public class TerrestrialTest {

    private Resource resource;
    private Tile terrestrial;
    private Player player;
    private Army army;
    private ByteArrayOutputStream outContent;

    @BeforeEach
    public void before() {
        resource = new Resource("resource");
        terrestrial = new Terrestrial(resource, "Terrestrial");
        army = new Army();
        player = new Player("player");
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    /**
     * Tests if a Terrestrial instance is correctly initialized.
     * Verifies the default name, resource, owner, and building values.
     */
    @Test
    public void testTerrestrialConstructor() {
        assertEquals("Terrestrial", terrestrial.getName());
        assertEquals(resource, terrestrial.getResource());
        assertNull(terrestrial.getOwner());
        assertNull(terrestrial.getBuilding());
    }

    @Test
    public void testGetName() {
        assertEquals("Terrestrial", terrestrial.getName());
    }

    @Test
    public void testGetResource() {
        assertEquals(resource, terrestrial.getResource());
    }

    @Test
    public void testGetOwner() {
        assertNull(terrestrial.getOwner());
        terrestrial.setOwner(player);
        assertEquals(player, terrestrial.getOwner());
    }

    @Test
    public void testGetBuilding() {
        assertNull(terrestrial.getBuilding());
        terrestrial.setBuilding(army);
        assertEquals(army, terrestrial.getBuilding());
    }

    /**
     * Tests if a Terrestrial tile is displayed correctly.
     * Ensures displayTile() prints "Te".
     */
    @Test
    public void testDisplayTile() {
        terrestrial.displayTile();
        assertEquals("Te", outContent.toString().trim());
    }
}
