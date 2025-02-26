package game_util.building;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import game_util.*;
import game_util.resource.*;
import game_util.tile.Tile;
import game_util.tile.terrestre.*;
import game_util.building.*;


public class CampTest {

    @Test
    public void CampConstructorTest() {
        Camp camp = new Camp();
        assertEquals(1, camp.getSize());
        assertEquals("Camp", camp.getName());
    }
}
