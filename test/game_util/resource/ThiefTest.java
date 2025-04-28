package game_util.resource;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class ThiefTest {

    private Thief thief;
    private Thief thief2;
    private Resource fish;

    @BeforeEach
    public void before(){
        thief = new Thief();
        thief2 = new Thief();
        fish = new Resource("Fish");
    }
    
    @Test
    public void testThiefConstructor(){
        assertEquals("Thief", thief.getName());
    }

    @Test
    public void testGetName(){
        assertEquals("Thief", thief.getName());
    }

    @Test
    public void testEquals(){
        assertFalse(fish.equals(thief));
        assertTrue(thief2.equals(thief));
    }
    
}
