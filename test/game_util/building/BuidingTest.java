package game_util.building;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BuidingTest {

    @Test
    public void testConstructor(){
        Building building = new Building(1,1,"building");
        assertEquals(1, building.getSize());
        assertEquals(1, building.getMultiplicatorResource());
        assertEquals("building", building.getName());
    }



}
