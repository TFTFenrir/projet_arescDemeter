package game_util.tile.aquatique;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.*;

import game_util.resource.*;
import game_util.tile.*;
import game_util.*;

public class AquatiqueTest {

    private Resource resource;
    private Tile aquatique;
    private Player player;
    private ByteArrayOutputStream outContent;

    @BeforeEach
    void before() {
        resource = new Resource("resource");
        aquatique = new Aquatique(resource, "Aquatique");
        outContent = new ByteArrayOutputStream();
        player = new Player("player");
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
