package game_util.actions;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import game_util.*;
import game_util.resource.*;
import game_util.tile.terrestre.*;
import game_util.tile.aquatique.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BuildArmyActionTest {

    BuildArmyAction action;
    Board board;
    Player player;
    Wood wood;
    Wheat wheat;
    Sheep sheep;
    Warrior warrior;
    Position pos;
    Terrestrial terrestrial;

    @BeforeEach
    public void before() {
        action = new BuildArmyAction();
        board = new Board(2,2);
        player = new Player("player1");
        wood = new Wood();
        wheat = new Wheat();
        sheep = new Sheep();
        warrior = new Warrior();
        pos = new Position(0, 0);
        terrestrial = new Terrestrial(null, "Terrestrial");
        board.putTile(pos, terrestrial); // On place une case terrestre à la position
    }

    @Test
    public void testCanBeExecuted() {
        player.addResource(wood, 1);
        player.addResource(wheat, 1);
        player.addResource(sheep, 1);
        player.addResource(warrior, 1);
        assertTrue(action.canBeExecuted(player, board));
    }

    @Test
    public void testCanBeExecutedNotEnoughResources() {
        player.addResource(wood, 1);
        player.addResource(wheat, 0); // Pas assez de blé
        player.addResource(sheep, 1);
        player.addResource(warrior, 1);
        assertFalse(action.canBeExecuted(player, board));
    }

    @Test
    public void testCanBeExecutedAtForArmy() {
        // Arrange
        Terrestrial tile = new Field();
        tile.setOwner(null);
        tile.setBuilding(null);

        Board board = new Board(5, 5);
        Position pos = new Position(0, 0);
        board.putTile(pos, tile);

        Player player = new Player("TestPlayer");

        List<Position> island = new ArrayList<>();
        island.add(pos);
        List<List<Position>> islands = new ArrayList<>();
        islands.add(island);

        // Simuler que canBuildArmyOnIsland renvoie true
        // Ajouter une armée ou une possession sur l'île
        Position armyPos = new Position(0, 1);
        Terrestrial armyTile = new Field();
        armyTile.setOwner(player);
        board.putTile(armyPos, armyTile);
        island.add(armyPos);

        // Act & Assert
        assertTrue(action.canBeExecutedAt(board, pos, player));
    }


    @Test
    public void testCanBeExecutedAtNotTerrestrial() {
        Sea sea = new Sea();
        board.putTile(pos, sea);
        assertFalse(action.canBeExecutedAt(board, pos, player));
    }

    @Test
    public void testCanBeExecutedAtWithOwner() {
        board.setTileOwner(pos, new Player("other"));
        assertFalse(action.canBeExecutedAt(board, pos, player));
    }

    @Test
    public void testExecuteSuccess() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));
    
        // Préparer le terrain
        Terrestrial tile = new Field();
        tile.setOwner(null); // Pas encore de propriétaire
        tile.setBuilding(null); // Pas de bâtiment
    
        board.putTile(pos, tile);
    
        List<Position> island = new ArrayList<>();
        island.add(pos);
        List<List<Position>> islands = new ArrayList<>();
        islands.add(island);
    
        // Le joueur possède aussi une case pour valider canBuildArmyOnIsland
        Position ownedPos = new Position(0, 1);
        Terrestrial ownedTile = new Field();
        ownedTile.setOwner(player);
        board.putTile(ownedPos, ownedTile);
        island.add(ownedPos);
    
        // Ressources
        player.addResource(wood, 1);
        player.addResource(wheat, 1);
        player.addResource(sheep, 1);
        player.addResource(warrior, 1);
    
        assertTrue(action.canBeExecuted(player, board));    // << AJOUTÉ
        assertTrue(action.canBeExecutedAt(board, pos, player)); // << AJOUTÉ
    
        action.execute(board, player, pos);
    
        System.setOut(originalOut);
        String expectedOutput = player.getName() + " a construit une armée à la position " + pos;
        assertTrue(outContent.toString().contains(expectedOutput));
    }
    

    @Test
    public void testExecuteFail() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));
    
        player.clearAllResources();
        assertFalse(action.canBeExecuted(player, board)); // << AJOUTÉ
    
        action.execute(board, player, pos);
    
        System.setOut(originalOut);
        String expectedOutput = "Vous n'avez pas les ressources nécessaires pour construire une armée";
        assertTrue(outContent.toString().contains(expectedOutput));
    }
    

    @Test
    public void testToString() {
        assertEquals("Construire une armée (1 Warrior, 1 Wood, 1 Sheep, 1 Wheat)", action.toString());
    }
}
