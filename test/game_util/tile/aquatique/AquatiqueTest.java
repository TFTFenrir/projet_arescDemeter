package game_util.tile.aquatique;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.io.*;

import game_util.resource.*;
import game_util.tile.*;
<<<<<<< HEAD
=======
import game_util.*;
import game_util.building.*;
>>>>>>> 8ebee7c1bd053f696ca7c36c00afbdbb2e84fa5e

public class AquatiqueTest {

    private Resource resource;
    private Tile aquatique;
<<<<<<< HEAD
=======
    private Player player;
    private Army army;
>>>>>>> 8ebee7c1bd053f696ca7c36c00afbdbb2e84fa5e
    private ByteArrayOutputStream outContent;

    @BeforeEach
    public void before() {
        resource = new Resource("resource");
        aquatique = new Aquatique(resource, "Aquatique");
        army = new Army();
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    /**
     * Tests if a Aquatique instance is correctly initialized.
     * Verifies the default name, resource, owner, and building values.
     */
    @Test
    public void testAquatiqueConstructor() {
        assertEquals("Aquatique", aquatique.getName());
        assertEquals(resource, aquatique.getResource());
        assertNull(aquatique.getOwner());
        assertNull(aquatique.getBuilding());
    }

    @Test
    public void testGetName() {
        assertEquals("Aquatique", aquatique.getName());
    }

    @Test
    public void testGetResource() {
        assertEquals(resource, aquatique.getResource());
    }

    @Test
    public void testGetOwner() {
        assertNull(aquatique.getOwner());
        aquatique.setOwner(player);
        assertEquals(player, aquatique.getOwner());
    }

    @Test
    public void testGetBuilding() {
        assertNull(aquatique.getBuilding());
        aquatique.setBuilding(army);
        assertEquals(army, aquatique.getBuilding());
    }

    /**
     * Tests if a Aquatique tile is displayed correctly.
     * Ensures displayTile() returns "Aq".
     */
    @Test
    public void testDisplayTile() {
        aquatique.displayTile();
        assertEquals("Aq", outContent.toString().trim());
    }
}
