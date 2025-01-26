package game_util.resource;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;


public class WarriorTest {
    
    @Test
    public void testWarriorConstructor(){
        Resource warrior = new Warrior();
        assertEquals("Warrior", warrior.getName());
    }

}