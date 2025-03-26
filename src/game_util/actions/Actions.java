package game_util.actions;
import game_util.Player;

public interface Actions {
    boolean isPossible(Player player);
    void execute(Player player);
    void display();
}
