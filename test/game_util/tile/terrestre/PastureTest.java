package game_util.tile.terrestre;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.*;

import game_util.resource.*;
import game_util.tile.*;

public class PastureTest {

    /**
     * Tests if a Pasture instance is correctly initialized.
     * Verifies the default name, resource, owner, and building values.
     */
    @Test
    public void testPastureConstructor(){
        Resource sheep = new Sheep();
        Tile Pasture = new Pasture();
        assertEquals("Pasture",Pasture.getName());
        assertEquals(sheep, Pasture.getResource());
        assertEquals(null, Pasture.getOwner());
        assertEquals(null, Pasture.getBuilding());
    }

     /**
     * Tests if a Pasture tile is displayed correctly.
     * Ensures displayTile() returns "Pa".
     */
    @Test 
    public void testdisplayTile() {
        Resource sheep = new Sheep();
        Tile Pasture = new Pasture();
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        Pasture.displayTile();
        assertEquals("Pa", outContent.toString().trim());
    }
}
