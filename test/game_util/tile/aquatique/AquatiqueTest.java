package game_util.tile.aquatique;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import game_util.tile.aquatique.Aquatique;

public class AquatiqueTest {
    @Test void displayTileTest() {
        Aquatique aquatique = new Aquatique();
        assertEquals("Aquatique", aquatique.displayTile());
    }
}
