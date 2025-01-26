package game_util.tile.terrestre;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import game_util.resource.*;
import game_util.tile.*;

public class PastureTest {

    /**
     * Tests if a Pasture instance is correctly initialized.
     * Verifies the default name, resource, owner, and building values.
     */
    @Test
    public void testPastureConstructor(){
        Pasture pasture = new Pasture();
        assertEquals("Pasture",pasture.getName());
        assertEquals("Sheep", pasture.getResource());
        assertEquals(null, pasture.getOwner());
        assertEquals(null, pasture.getBuilding());
    }
    
     /**
     * Tests if a Pasture tile is displayed correctly.
     * Ensures displayTile() returns "Pasture".
     */  
    @Test void displayTileTest() {
        Pasture pasture = new Pasture();
        assertEquals("Pasture",pasture.displayTile());
    }


}
