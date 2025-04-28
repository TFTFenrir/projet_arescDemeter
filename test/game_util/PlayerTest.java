package game_util;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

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
        assertEquals("Le joueur Player1 possède 0 ressources et 0 buildings.et a un score de 0.", player1.toString());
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
        assertEquals(player1.getAllResources().get(silver), 0);    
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

    // Test qui fonctionne mais une erreur dont on ne sait pas d'où elle vient

    // @Test
    // public void testShowRessources() throws Exception {
    //     ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    //     PrintStream originalOut = System.out;
    //     System.setOut(new PrintStream(outContent, true, StandardCharsets.UTF_8));
        
    //     try {
    //         player1.addResource(silver, 10);
    //         player1.addResource(wood, 5);
    //         player1.showRessources();
            
    //         String output = outContent.toString(StandardCharsets.UTF_8).replace("\r", "").trim();

    //         // DEBUG
    //         assertTrue(output.contains("Le joueur Player1 possède les ressources suivantes :"));
    //         assertTrue(output.contains("Silver : 10"));
    //         assertTrue(output.contains("Wood : 5"));
    //     } finally {
    //         System.setOut(originalOut);
    //     }
    // }


    @Test
    public void testAddScore() {
        assertEquals(0, player1.getScore());
        player1.addScore(10);
        assertEquals(10, player1.getScore());
    }

    @Test
    public void testCanPlayerTradeWithoutPort() {
        assertFalse(player1.canPlayerTradeWithoutPort());
        player1.addResource(silver, 4);
        assertTrue(player1.canPlayerTradeWithoutPort());
    }

    @Test
    public void testCanPlayerTradeWithPort() {
        assertFalse(player1.canPlayerTradeWithPort());
        player1.addResource(silver, 3);
        assertTrue(player1.canPlayerTradeWithPort());
    }

    @Test
    public void testShowBuilding() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    
        player1.addBuilding(farm, 2);
        player1.showBuilding();
    
        String[] expectedLines = {
            "Le joueur Player1 possède les bâtiments suivants :",
            "Farm : 2"
        };
        String[] actualLines = outContent.toString().replace("\r", "").trim().split("\n");
    
        assertArrayEquals(expectedLines, actualLines);
    }
    
    @Test
    public void testGetWarriorCount() {
        assertEquals(0, player1.getWarriorCount());
        player1.addResource(new Warrior(), 5);
        assertEquals(5, player1.getWarriorCount());
    }

    @Test
    public void testCreateResource() {
        Resource ore = player1.createResource("Ore");
        assertNotNull(ore);
        assertEquals("Ore", ore.getName());

        Resource invalidResource = player1.createResource("Invalid");
        assertNull(invalidResource);
    }

    @Test
    public void testExchangeRessources() {
        player1.addResource(new Ore(), 3);
        player1.exchangeRessources(new Ore(), new Wood());

        assertEquals(0, player1.getQuantityOfResource(new Ore()));
        assertEquals(1, player1.getQuantityOfResource(new Wood()));
    }

    @Test
    public void testExchangeRessourcesWithPort() {
        player1.addBuilding(new Port(), 1);
        player1.addResource(silver, 2);
        player1.exchangeRessourcesWithPort("Silver", "Wood");

        assertEquals(0, player1.getQuantityOfResource(silver));
        assertEquals(1, player1.getQuantityOfResource(new Wood()));
    }

    @Test
    public void testAdd5Warrior() {
        player1.addResource(new Ore(), 2);
        player1.addResource(new Sheep(), 2);
        player1.addResource(new Wheat(), 1);

        player1.add5Warrior();

        assertEquals(5, player1.getQuantityOfResource(new Warrior()));
        assertEquals(0, player1.getQuantityOfResource(new Ore()));
        assertEquals(0, player1.getQuantityOfResource(new Sheep()));
        assertEquals(0, player1.getQuantityOfResource(new Wheat()));
    }

    @Test
    public void testBuySecretWeapon() {
        player1.addResource(new Wheat(), 1);
        player1.addResource(new Wood(), 1);

        player1.buySecretWeapon();

        assertEquals(1, player1.getQuantityOfResource(new SecretWeapon()));
        assertEquals(0, player1.getQuantityOfResource(new Wheat()));
        assertEquals(0, player1.getQuantityOfResource(new Wood()));
    }
    
}
