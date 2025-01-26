package game_util.tile.terrestre;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.io.*;

import game_util.resource.*;
import game_util.tile.*;

public class FieldTest {

    /**
     * Tests if a Field instance is correctly initialized.
     * Verifies the default name, resource, owner, and building values.
     */
    @Test
    public void testFieldConstructor(){
        Resource wheat = new Wheat();
        Tile field = new Field();
        assertEquals("Field",field.getName()); 
        assertEquals(wheat, field.getResource());
        assertEquals(null, field.getOwner());
        assertEquals(null, field.getBuilding());
    }
    

     /**
     * Tests if a Field tile is displayed correctly.
     * Ensures displayTile() returns "Fi".
     */
    @Test 
    public void testdisplayTile() {
        Resource wheat = new Wheat();
        Tile field = new Field();
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        field.displayTile();
        assertEquals("Fi", outContent.toString().trim());
    }

}
