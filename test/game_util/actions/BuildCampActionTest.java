package game_util.actions;

import game_util.*;
import game_util.building.*;
import game_util.resource.*;
import game_util.tile.terrestre.*;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.io.*;

public class BuildCampActionTest {

    BuildCampAction action;
    Board board;
    Player player;
    Position pos;
    Wood wood;
    Ore ore;
    Army army;
    Camp camp;

    @BeforeEach
    public void before() {
        action = new BuildCampAction();
        board = new Board(3,3);
        player = new Player("player1");
        pos = new Position(1, 1);
        wood = new Wood();
        ore = new Ore();
        army = new Army();
        camp = new Camp();

        board.putTile(pos, new Field());
        board.setTileBuilding(pos, army);
        board.setTileOwner(pos, player); 
        player.addBuilding(army, 1); // Ajout d'une armée au joueur
    }

    @Test
    public void testCanBeExecutedNoResources() {
        // Les ressources ne sont pas ajoutées, donc le joueur n'a ni bois ni minerai
        assertFalse(action.canBeExecuted(player, board));
    }
    
    @Test
    public void testCanBeExecutedOnlyWood() {
        player.addResource(wood, 2); // Ajout de bois uniquement
        assertFalse(action.canBeExecuted(player, board));
    }
    
    @Test
    public void testCanBeExecutedOnlyOre() {
        player.addResource(ore, 3); // Ajout de minerai uniquement
        assertFalse(action.canBeExecuted(player, board));
    }
    
    @Test
    public void testCanBeExecutedAtNullTile() {
        Position invalidPos = new Position(2, 2); // Position sans tuile
        assertFalse(action.canBeExecutedAt(board, invalidPos, player));
    }
    
    @Test
    public void testExecuteNoArmyOnTile() {
        board.setTileBuilding(pos, camp); // Remplacement de l'armée par un camp
    
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    
        action.execute(board, player, pos);
    
        System.setOut(System.out);
        String output = outContent.toString();
        assertTrue(output.contains("Impossible d'améliorer l'armée en camp à la position " + pos));
    }
    
    @Test
    public void testExecuteNotEnoughResources() {
        player.addResource(wood, 1); // Pas assez de bois
        player.addResource(ore, 2); // Pas assez de minerai
    
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    
        action.execute(board, player, pos);
    
        System.setOut(System.out);
        String output = outContent.toString();
        assertTrue(output.contains("Impossible d'améliorer l'armée en camp à la position " + pos));
    }
    
    @Test
    public void testExecuteArmyRemoved() {
        player.addResource(wood, 2);
        player.addResource(ore, 3);
    
        action.execute(board, player, pos);
    
        assertEquals(0, player.getAllBuildings().getOrDefault(army, 0));
    }
    
    @Test
    public void testExecuteCampAdded() {
        player.addResource(wood, 2);
        player.addResource(ore, 3);
    
        action.execute(board, player, pos);
    
        assertEquals(1, player.getQuantityOfBuilding(new Camp()));
        assertTrue(board.getTile(pos).getBuilding() instanceof Camp);
    }

}
