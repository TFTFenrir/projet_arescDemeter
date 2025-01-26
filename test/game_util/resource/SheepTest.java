package game_util.resource;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;


public class SheepTest {
    
    @Test
    public void testSheepConstructor(){
        Resource sheep = new Sheep();
        assertEquals("Sheep", sheep.getName());
    }

}