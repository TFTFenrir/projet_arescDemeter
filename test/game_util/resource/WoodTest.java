package game_util.resource;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;


public class WoodTest {

    private Wood wood;
    private Wood wood2;
    private Resource fish;

    @BeforeEach
    public void before(){
        wood = new Wood();
        wood2 = new Wood();
        fish = new Resource("Fish");
    }
    
    @Test
    public void testWoodConstructor(){
        assertEquals("Wood", wood.getName());
    }

    @Test
    public void testGetName(){
        assertEquals("Wood", wood.getName());
    }

    @Test
    public void testEquals(){
        assertFalse(fish.equals(wood));
        assertTrue(wood2.equals(wood));
    }

}