package game_util.tile.terrestre;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import game_util.tile.terrestre.Forest;

public class ForestTest {

    /**
     * Tests if a Forest tile is displayed correctly.
     * Ensures displayTile() returns "Forest".
     */
    @Test void displayTileTest() {
        Forest forest = new Forest();
        assertEquals("Forest", forest.displayTile());
    }

    /**
     * Tests if a Forest instance is initialized correctly.
     * Verifies default name, resource, owner, and building values.
     */
    @Test void testForestConstructor(){
        Forest forest = new Forest();
        assertEquals("Forest",forest.getName());
        assertEquals("Wood", forest.getResource());
        assertEquals(null, forest.getOwner());
        assertEquals(null, forest.getBuilding());
    }
  
}
