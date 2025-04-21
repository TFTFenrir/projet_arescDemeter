package game_util;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.io.*;

import game_util.resource.*;
import game_util.building.*;

public class PlayerTest {
    
    private Player player1;
    private Resource silver;
    private Resource wood;
    private Building farm;
    
    @BeforeEach
    public void before() {
        player1 = new Player("Player1");
        silver = new Resource("Silver");
        wood = new Resource("Wood");
        farm = new Farm();
    }
    
    @Test
    public void testConstructor(){
        assertEquals("Player1", player1.getName());
        assertEquals(0, player1.getAllResources().size());
        assertEquals(0, player1.getAllBuildings().size());
    }

    @Test
    public void testGetName(){
        assertEquals("Player1", player1.getName());
    }

    @Test
    public void testGetAllResources(){
        assertTrue(player1.getAllResources().isEmpty());
    }

    @Test 
    public void testGetAllBuildings(){
        assertTrue(player1.getAllBuildings().isEmpty());
    }

    @Test
    public void testCountOfResource(){
        assertEquals(0, player1.countOfResource());
        player1.getAllResources().put(silver, 1);
        assertEquals(1, player1.countOfResource());
    }

    @Test
    public void testCountOfBuilding(){
        assertEquals(0, player1.countOfBuilding());
        player1.getAllBuildings().put(farm, 1);
        assertEquals(1, player1.countOfBuilding());
    }

    @Test
    public void testToString(){
        assertEquals("Le joueur Player1 possède 0 ressources et 0 buildings.", player1.toString());
    }

    @Test
    public void testAddResource(){
        player1.addResource(silver, 1);
        assertTrue(player1.getAllResources().containsKey(silver));
        assertEquals(1, player1.getAllResources().get(silver));
    }
    
    @Test
    public void testRemoveResource(){
        player1.addResource(silver, 1);
        player1.removeResource(silver, 1);
        assertEquals(player1.getAllResources().get(silver), null);    
    }

    @Test
    public void testAddBuilding(){
        player1.addBuilding(farm, 1);
        assertTrue(player1.getAllBuildings().containsKey(farm));
        assertEquals(1, player1.getAllBuildings().get(farm));
    }

    @Test
    public void testRemoveBuilding(){
        player1.addBuilding(farm, 1);
        player1.removeBuilding(farm, 1);
        assertEquals(player1.getAllBuildings().get(farm), null);
    }

    @Test
    public void testGetQuantityOfResource() {
        assertEquals(0, player1.getQuantityOfResource(silver));
        player1.addResource(silver, 10);
        assertEquals(10, player1.getQuantityOfResource(silver));
        assertEquals(0, player1.getQuantityOfResource(wood));
    }

    @Test
    public void testGetQuantityOfBuilding() {
        assertEquals(0, player1.getQuantityOfBuilding(farm));
        player1.addBuilding(farm, 5);
        assertEquals(5, player1.getQuantityOfBuilding(farm));
    }

    @Test
    public void testShowRessources() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        
        player1.addResource(silver, 10);
        player1.addResource(wood, 5);
        player1.showRessources();
        
        assertEquals("Le joueur Player1 possède les ressources suivantes :\r\n" + //
                        "Silver : 10\r\n" + //
                        "Wood : 5", outContent.toString().trim());

    }
    
}
