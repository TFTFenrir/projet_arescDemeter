package play;
import game.Demeter;
import game_util.Player;
import game.Game;
import game_util.Board;
import game_util.Position;

public class DemeterMain {
    // TODO

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        Demeter demeter = new Demeter(5, 2, 4);
        demeter.startGame();
        while (demeter.isWinner() == null){
            for (int i = 0; i < demeter.getNbPlayers(); i++){
                Player player = demeter.getPlayer(i);
                demeter.playATurn(player);
                demeter.calculateScore(player);
            }
        } 
    }
}
