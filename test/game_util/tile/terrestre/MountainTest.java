package game_util.tile.terrestre;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.io.*;

import game_util.resource.*;
import game_util.tile.*;

public class MountainTest {
    
    /**
     * Tests if a Mountain instance is correctly initialized.
     * Verifies the default name, resource, owner, and building values.
     */
    @Test
    public void testMountainConstructor(){
        Resource ore = new Ore();
        Tile Mountain = new Mountain();
        assertEquals("Mountain",Mountain.getName());
        assertEquals(ore, Mountain.getResource());
        assertEquals(null, Mountain.getOwner());
        assertEquals(null, Mountain.getBuilding());
    }

     /**
     * Tests if a Mountain tile is displayed correctly.
     * Ensures displayTile() returns "Mo".
     */
    @Test 
    public void testdisplayTile() {
        Resource ore = new Ore();
        Tile Mountain = new Mountain();
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        Mountain.displayTile();
        assertEquals("Mo", outContent.toString().trim());
    }

}
