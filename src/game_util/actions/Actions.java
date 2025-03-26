package game_util.actions;
import game_util.Player;
import game_util.Position;

public interface Actions {
    boolean isPossible(Player player);
    void execute(Player player, Position pos);
    void display();
}
