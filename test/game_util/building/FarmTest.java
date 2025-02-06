package game_util.building;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class FarmTest {
    
    @Test 
    public void testConstructor() {
        Farm farm = new Farm();
        assertEquals("Farm", farm.getName());
        assertEquals(1, farm.getSize());
        assertEquals(1, farm.getMultiplicatorResource());
    }

    @Test 
    public void testEvolve() {
        Farm farm = new Farm();
        farm.evoluteToExploitation();
        assertEquals(2, farm.getSize());
        assertEquals(2, farm.getMultiplicatorResource());
    }

    @Test 
    public void testDisplayBuilding() {
        Farm farm = new Farm();
        farm.displayBuilding();
        assertEquals("Fa", farm.getName().substring(0, 2));
    }

    @Test 
    public void testGetName() {
        Farm farm = new Farm();
        assertEquals(farm.getName(), "Farm");
    }

    @Test 
    public void testGetSize() {
        Farm farm = new Farm();
        assertEquals(farm.getSize(), 1);
    }

    @Test 
    public void testGetMultiplicatorResource() {
        Farm farm = new Farm();
        assertEquals(farm.getMultiplicatorResource(), 1);
    }

}
