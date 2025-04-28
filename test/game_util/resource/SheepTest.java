package game_util.resource;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class SheepTest {

    private Sheep sheep;
    private Sheep sheep2;
    private Resource fish;

    @BeforeEach
    public void before(){
        sheep = new Sheep();
        sheep2 = new Sheep();
        fish = new Resource("Fish");
    }
    
    @Test
    public void testSheepConstructor(){
        assertEquals("Sheep", sheep.getName());
    }

    @Test
    public void testGetName(){
        assertEquals("Sheep", sheep.getName());
    }

    @Test
    public void testEquals(){
        assertFalse(fish.equals(sheep));
        assertTrue(sheep2.equals(sheep));
    }

}