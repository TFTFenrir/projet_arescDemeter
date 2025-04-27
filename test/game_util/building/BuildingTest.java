package game_util.building;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BuildingTest {

    @Test
    public void testConstructor(){
        Army army = new Army();
        assertEquals(1, army.getSize());
        assertEquals(1, army.getMultiplicatorResource());
        assertEquals("Army", army.getName());
    }

    @Test
    public void testGetName(){
        Army army = new Army();
        assertEquals("Army", army.getName());
    }

    @Test
    public void testGetSize(){
        Army army = new Army();
        assertEquals(1, army.getSize());
    }

    @Test
    public void testGetMultiplicatorResource(){
        Army army = new Army();
        assertEquals(1, army.getMultiplicatorResource());
    }

}
