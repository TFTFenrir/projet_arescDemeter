package game_util.tile.aquatique;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.*;

import game_util.resource.Resource;
import game_util.tile.Tile;

public class SeaTest {

    /**
     * Tests if a Sea instance is correctly initialized.
     * Verifies the default name, resource, owner, and building values.
     */
    @Test
    public void testSeaConstructor(){
        Resource resource = new Resource("resource");
        Tile Sea = new Sea();
        assertEquals("Sea",Sea.getName());
        assertEquals(null, Sea.getResource());
        assertEquals(null, Sea.getOwner());
        assertEquals(null, Sea.getBuilding());
    }

     /**
     * Tests if a Sea tile is displayed correctly.
     * Ensures displayTile() returns "Se".
     */
    @Test 
    public void testdisplayTile() {
        Resource resource = new Resource("resource");
        Tile Sea = new Sea();
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        Sea.displayTile();
        assertEquals("Se", outContent.toString().trim());
    }
}
