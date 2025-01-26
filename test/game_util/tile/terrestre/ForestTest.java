package game_util.tile.terrestre;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import game_util.tile.terrestre.Forest;

public class ForestTest {

    // test if a forest Tile is well display
    @Test void displayTileTest() {
        Forest forest = new Forest();
        assertEquals("Forest", forest.displayTile());
    }

    // test if an istance of forest is well build at her creation 
    @Test void testForesteConstructor(){
        Forest forest = new Forest();
        assertEquals("Forest",forest.getName());
        assertEquals("Wood", forest.getResource());
        assertEquals(null, forest.getOwner());
        assertEquals(null, forest.getBuilding());
    }
  
}
