package game_util.tile.terrestre;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import game_util.tile.terrestre.Forest;

public class ForestTest {
    @Test void displayTileTest() {
        Forest forest = new Forest();
        assertEquals("Forest", forest.displayTile());
    }  
}
