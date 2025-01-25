package game_util.tile.aquatique;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import game_util.tile.aquatique.Sea;

public class SeaTest {
    @Test void displayTileTest() {
        Sea sea = new Sea();
        assertEquals("Sea", sea.displayTile());
    }
}
