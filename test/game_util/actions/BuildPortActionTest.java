package game_util.actions;

import game_util.*;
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
        Position position = new Position(2, 2);
        Position position2 = new Position(2, 3);
        Position position3 = new Position(2, 4);
        Position position4 = new Position(3, 2);

        board.putTile(position, new Field());
        board.putTile(position2, new Sea());
        board.putTile(position3, new Sea());
        board.putTile(position4, new Sea());

        assertTrue(action.canBeExecutedAt(board, position, player));
    }

    @Test
    public void testExecute() {
        BuildPortAction action = new BuildPortAction();
        Player player = new Player("TestPlayer");
        Board board = new Board(5);
        Position position = new Position(2, 2);
        Position position2 = new Position(2, 3);
        Position position3 = new Position(2, 4);
        Position position4 = new Position(3, 2);

        board.putTile(position, new Field());
        board.putTile(position2, new Sea());
        board.putTile(position3, new Sea());
        board.putTile(position4, new Sea());

        player.addResource(new Wood(), Port.nbMinWoodToBuildPort);
        player.addResource(new Sheep(), Port.nbMinSheepToBuildPort);
        action.execute(board, player, position);

        assertTrue(board.getTile(position).getBuilding() instanceof Port);
    }
}
