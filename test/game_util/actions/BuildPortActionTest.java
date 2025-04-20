package game_util.actions;

import game_util.*;
import game_util.building.Army;
import game_util.building.Farm;
import game_util.building.Port;
import game_util.resource.*;
import game_util.tile.aquatique.Sea;
import game_util.tile.terrestre.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class BuildPortActionTest {

    //TODO

    @Test
    public void testCanBeExecuted() {
        BuildPortAction action = new BuildPortAction();
        Player player = new Player("TestPlayer");
        Board board = new Board(5);
        Position position = new Position(2, 2);

        board.putTile(position, new Field());
        player.addResource(new Wood(), 1);
        player.addResource(new Sheep(), 2);

        assertTrue(action.canBeExecuted(player));
    }

    @Test
    public void testCannotBeExecutedDueToLackOfResources() {
        BuildPortAction action = new BuildPortAction();
        Player player = new Player("TestPlayer");
        Board board = new Board(5);
        Position position = new Position(2, 2);

        board.putTile(position, new Field());

        assertFalse(action.canBeExecuted(player));
    }

    @Test
    public void testCanBeExecutedAt() {
        BuildPortAction action = new BuildPortAction();
        Player player = new Player("TestPlayer");
        Board board = new Board(5);
        Forest forest = new Forest();
        Mountain mountain = new Mountain();
        Pasture pasture = new Pasture();
        Sea sea = new Sea();
        Army army = new Army();
        Farm farm = new Farm();
        Wood wood = new Wood();
        Sheep sheep = new Sheep();

        // Initialisation de l'île
        Position pos1 = new Position(0, 0);
        Position pos2 = new Position(0, 1);
        Position pos3 = new Position(1, 0);
        Position pos4 = new Position(1, 1);

        board.putTile(pos1, forest);
        board.putTile(pos2, mountain);
        board.putTile(pos3, pasture);
        board.putTile(pos4, sea);

        board.setTileOwner(pos1, player);
        board.setTileOwner(pos2, player);
        board.setTileBuilding(pos1, army);
        board.setTileBuilding(pos2, farm);

        // Ajout des ressources nécessaires
        player.addResource(wood, 1);
        player.addResource(sheep, 2);

        // Vérifie que le port peut être construit sur une position valide
        assertTrue(action.canBeExecutedAt(board, pos4, player));

        // Vérifie qu'il ne peut pas être construit sur une position invalide
        assertFalse(action.canBeExecutedAt(board, pos1, player));
    }

    @Test
    public void testExecute() {
        BuildPortAction action = new BuildPortAction();
        Player player = new Player("TestPlayer");
        Board board = new Board(5);
        Position position = new Position(2, 2);

        board.putTile(position, new Sea());

        // Ajout des ressources nécessaires
        player.addResource(new Wood(), Port.nbMinWoodToBuildPort);
        player.addResource(new Sheep(), Port.nbMinSheepToBuildPort);

        // Exécution de l'action
        action.execute(board, player, position);

        // Vérifie que le port a été construit
        assertTrue(board.getTile(position).getBuilding() instanceof Port);

        // Vérifie que les ressources ont été consommées
        assertEquals(0, player.getQuantityOfResource(new Wood()));
        assertEquals(0, player.getQuantityOfResource(new Sheep()));
    }
}
