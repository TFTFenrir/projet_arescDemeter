package game_util.resource;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class WarriorTest {

    private Warrior warrior;
    private Warrior warrior2;
    private Resource fish;

    @BeforeEach
    public void before(){
        warrior = new Warrior();
        warrior2 = new Warrior();
        fish = new Resource("Fish");
    }
    
    @Test
    public void testWarriorConstructor(){
        assertEquals("Warrior", warrior.getName());
    }

    @Test
    public void testGetName(){
        assertEquals("Warrior", warrior.getName());
    }

    @Test
    public void testEquals(){
        assertFalse(fish.equals(warrior));
        assertTrue(warrior2.equals(warrior));
    }

}