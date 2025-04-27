package game_util.tile.terrestre;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.io.*;

import game_util.resource.*;
import game_util.tile.*;
import game_util.*;
import game_util.building.*;

public class FieldTest {

    private Resource wheat;
    private Tile field;
    private Player player;
    private Army army;
    private ByteArrayOutputStream outContent;

    @BeforeEach
    public void before() {
        wheat = new Wheat();
        field = new Field();
        army = new Army();
        outContent = new ByteArrayOutputStream();
        player = new Player("player");
        System.setOut(new PrintStream(outContent));
    }

    /**
     * Tests if a Field instance is correctly initialized.
     * Verifies the default name, resource, owner, and building values.
     */
    @Test
    public void testFieldConstructor() {
        assertEquals("Field", field.getName());
        assertEquals(wheat, field.getResource());
        assertNull(field.getOwner());
        assertNull(field.getBuilding());
    }

    @Test
    public void testGetName() {
        assertEquals("Field", field.getName());
    }

    @Test
    public void testGetResource() {
        assertEquals(wheat, field.getResource());
    }

    @Test
    public void testGetOwner() {
        assertNull(field.getOwner());
        field.setOwner(player);
        assertEquals(player, field.getOwner());
    }

    @Test
    public void testGetBuilding() {
        assertNull(field.getBuilding());
        field.setBuilding(army);
        assertEquals(army, field.getBuilding());
    }

    /**
     * Tests if a Field tile is displayed correctly.
     * Ensures displayTile() returns "Fi".
     */
    @Test
    public void testDisplayTile() {
        field.displayTile();
        assertEquals("Fi", outContent.toString().trim());
    }
}
