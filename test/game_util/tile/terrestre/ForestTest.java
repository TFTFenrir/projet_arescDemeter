package game_util.tile.terrestre;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.io.*;

import game_util.resource.*;
import game_util.tile.*;
import game_util.*;
import game_util.building.*;

public class ForestTest {

    private Resource wood;
    private Tile forest;
    private Player player;
    private Army army;
    private ByteArrayOutputStream outContent;

    @BeforeEach
    public void before() {
        wood = new Wood();
        forest = new Forest();
        army = new Army();
        player = new Player("player");
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    /**
     * Tests if a Forest instance is correctly initialized.
     * Verifies the default name, resource, owner, and building values.
     */
    @Test
    public void testForestConstructor() {
        assertEquals("Forest", forest.getName());
        assertEquals(wood, forest.getResource());
        assertNull(forest.getOwner());
        assertNull(forest.getBuilding());
    }

    @Test
    public void testGetName() {
        assertEquals("Forest", forest.getName());
    }

    @Test
    public void testGetResource() {
        assertEquals(wood, forest.getResource());
    }

    @Test
    public void testGetOwner() {
        assertNull(forest.getOwner());
        forest.setOwner(player);
        assertEquals(player, forest.getOwner());
    }

    @Test
    public void testGetBuilding() {
        assertNull(forest.getBuilding());
        forest.setBuilding(army);
        assertEquals(army, forest.getBuilding());
    }

    /**
     * Tests if a Forest tile is displayed correctly.
     * Ensures displayTile() prints "Fo".
     */
    @Test
    public void testDisplayTile() {
        forest.displayTile();
        assertEquals("Fo", outContent.toString().trim());
    }
}
