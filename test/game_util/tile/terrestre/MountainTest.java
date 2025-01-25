package game_util.tile.terrestre;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import game_util.tile.terrestre.Mountain;

public class MountainTest {
    @Test void displayTileTest() {
        Mountain mountain = new Mountain();
        assertEquals("Mountain", mountain.displayTile());
    }
}
