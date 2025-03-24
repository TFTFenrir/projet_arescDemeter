package game_util.resource;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;


public class WheatTest {

    private Wheat wheat;
    private Wheat wheat2;
    private Resource fish;
    
    @BeforeEach
    public void before(){
        wheat = new Wheat();
        wheat2 = new Wheat();
        fish = new Resource("Fish");
    }

    @Test
    public void testWheatConstructor(){
        assertEquals("Wheat", wheat.getName());
    }

    @Test
    public void testGetName(){
        assertEquals("Wheat", wheat.getName());
    }

    @Test
    public void testEquals(){
        assertFalse(fish.equals(wheat));
        assertTrue(wheat2.equals(wheat));
    }

}