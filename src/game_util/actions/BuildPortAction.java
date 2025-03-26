package game_util.actions;
import game_util.Player;
import game_util.Position;
import game_util.building.Port;

public class BuildPortAction implements Actions {
    private Port port = new Port();

    public void display() {
        System.out.println("BuildPortAction: Build a port if possible.");
    }

    public boolean isPossible(Player player) {
        return port.canBuild(player);
    }

    public void execute(Player player, Position pos) {
        if (isPossible(player)) {
            player.buildPort(pos);
            return;
        }
        return;
    }
    
}
