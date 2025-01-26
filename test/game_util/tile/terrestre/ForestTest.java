package game_util.tile.terrestre;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.io.*;

import game_util.resource.*;
import game_util.tile.*;

public class ForestTest {

    /**
     * Tests if a Forest instance is correctly initialized.
     * Verifies the default name, resource, owner, and building values.
     */
    @Test
    public void testForestConstructor(){
        Resource wood = new Wood();
        Tile Forest = new Forest();
        assertEquals("Forest",Forest.getName());
        assertEquals(wood, Forest.getResource());
        assertEquals(null, Forest.getOwner());
        assertEquals(null, Forest.getBuilding());
    }

     /**
     * Tests if a Forest tile is displayed correctly.
     * Ensures displayTile() returns "Fo".
     */
    @Test 
    public void testdisplayTile() {
        Resource wood = new Wood();
        Tile Forest = new Forest();
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        Forest.displayTile();
        assertEquals("Fo", outContent.toString().trim());
    }
  
}
