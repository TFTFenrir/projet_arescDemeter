package game_util.building;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;


public class CampTest {

    @Test
    public void CampConstructorTest() {
        Camp camp = new Camp();
        assertEquals(1, camp.getSize());
        assertEquals("Camp", camp.getName());
    }
}
