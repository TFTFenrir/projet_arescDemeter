package game_util.tile.aquatique;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.io.*;
import game_util.*;
import game_util.building.*;

public class SeaTest {

    private Sea Sea;
    private Player player;
    private Army army;
    private ByteArrayOutputStream outContent;

    @BeforeEach
    public void before() {
        Sea = new Sea();
        player = new Player("player");
        army = new Army();
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    /**
     * Tests if a Sea instance is correctly initialized.
     * Verifies the default name, resource, owner, and building values.
     */
    @Test
    public void testSeaConstructor(){
        assertEquals("Sea",Sea.getName());
        assertEquals(null, Sea.getResource());
        assertEquals(null, Sea.getOwner());
        assertEquals(null, Sea.getBuilding());
    }

    @Test
    public void testGetName() {
        assertEquals("Sea", Sea.getName());
    }

    @Test
    public void testGetResource() {
        assertEquals(null, Sea.getResource());
    }

    @Test
    public void testGetOwner() {
        assertEquals(null, Sea.getOwner());
        Sea.setOwner(player);
        assertEquals(player, Sea.getOwner());
    }

    @Test
    public void testGetBuilding() {
        assertEquals(null, Sea.getBuilding());
        Sea.setBuilding(army);
        assertEquals(army, Sea.getBuilding());
    }

     /**
     * Tests if a Sea tile is displayed correctly.
     * Ensures displayTile() returns "Se".
     */
    @Test 
    public void testdisplayTile() {
        Sea.displayTile();
        assertEquals("Se", outContent.toString().trim());
    }
}
