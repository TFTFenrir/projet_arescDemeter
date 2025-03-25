package game;

import game_util.Position;
import game_util.building.Farm;
import game_util.building.Port;
import game_util.resource.Ore;
import game_util.resource.Resource;
import game_util.resource.Wood;
import game_util.resource.Wheat;
import game_util.Player;
import game_util.resource.Thief;

import java.util.Map;
import java.util.Scanner;

/**
 * class to represent the game Demeter
 */
public class Demeter extends Game {

    /**
     * Attributes of the class Demeter
     */
    protected int nbThiefs;

    /**
     * Constructor of the class Demeter
     * @param size the size of the board
     * @param nbPlayers the number of players
     * @param nbThiefs the number of thiefs
     */
    public Demeter(int size, int nbPlayers, int nbThiefs){
        super(size, nbPlayers);
        this.nbThiefs = nbThiefs;
    }

    /**
     * Build a farm on the board
     * @param player the player who wants to build the farm
     * @param pos the position where the player wants to build the farm
     */
    public void buildFarm(Player player, Position pos){
        this.board.buildFarm(player, pos);
    }

    /**
     * Verify if the player can buy a thief
     * @param player the player who wants to buy a thief
     * @return true if the player can buy a thief, else false
     */
    public boolean canBuyThief(Player player) {
        if (this.nbThiefs > 0){
            Map<Resource, Integer> resources = player.getAllResources();
            boolean hasEnoughtOre = false;
            boolean hasEnoughtWood = false;
            boolean hasEnoughtWheat = false;
            for (Map.Entry<Resource, Integer> entry : resources.entrySet()){
                if (entry.getKey() instanceof Ore){
                    hasEnoughtOre = entry.getValue() >= 1;
                }
                if (entry.getKey() instanceof Wood){
                    hasEnoughtWood = entry.getValue() >= 1;
                }
                if (entry.getKey() instanceof Wheat){
                    hasEnoughtWheat = entry.getValue() >= 1;
                }
            }
            return hasEnoughtOre && hasEnoughtWood && hasEnoughtWheat;
        }
        return false;
    }

    /**
     * Buy a thief
     * @param player the player who wants to buy a thief
     */
    public void buyThief(Player player){
        if (canBuyThief(player)){
            player.removeResource(new Ore(),1);
            player.removeResource(new Wood(),1);
            player.removeResource(new Wheat(),1);
            player.addResource(new Thief(), 1);
        }
    }

    /**
     * Use a thief
     * @param player the player who wants to use the thief
     */
    public void useThief(Player player) {
        Resource resource = null;
        String resourceToSteal = null;
        try (java.util.Scanner scanner = new java.util.Scanner(System.in)) {
            System.out.println("Quelle ressource voulez-vous voler ? (Options: Ore, Wood, Wheat)");
            resourceToSteal = scanner.nextLine().trim();

            switch (resourceToSteal.toLowerCase()) {
                case "ore":
                    resource = new Ore();
                    break;
                case "wood":
                    resource = new Wood();
                    break;
                case "wheat":
                    resource = new Wheat();
                    break;
                default:
                    System.out.println("Ressource invalide.");
                    return;
            }
        }
        int stolenCount = 0;
        if (player != null && resource != null) {
            for (Player otherPlayer : this.players) {
                if (!otherPlayer.equals(player)) {
                    Map<Resource, Integer> resources = otherPlayer.getAllResources();
                    boolean hasEnoughResource = false;
                    for (Map.Entry<Resource, Integer> entry : resources.entrySet()) {
                        if (resource.getClass().isInstance(entry.getKey())) {
                            hasEnoughResource = entry.getValue() >= 1;
                            break;
                        }
                    }
                    if (hasEnoughResource) {
                        otherPlayer.removeResource(resource, 1);
                        stolenCount++;
                    }
                }
            }
            player.addResource(resource, stolenCount);
            player.removeResource(new Thief(), 1);
            System.out.println("Vous avez volé " + stolenCount + " " + resourceToSteal + "(s).");
        }
    }

    /**
     * Play a turn
     * @param player the player who will play the turn
     * @param n the number of the turn
     */
    public void playATurn(Player player, int n) {
        System.out.println("###   Tour " + n + "   ###");
        for (int i = 0; i < this.nbPlayers; i++){
            this.players[i].harvest();
        }
        // Afficher le joueur qui va jouer
        System.out.println("C'est au tour de " + player.getName() + " de jouer");
        try (java.util.Scanner scanner = new java.util.Scanner(System.in)) {
            boolean endTurn = false;
            while (!endTurn) {
                System.out.println("Choisissez une action :");
                System.out.println("1. Construire une ferme (1 bois, 1 minerai)");
                System.out.println("2. Construire un port (1 bois, 2 moutons)");
                System.out.println("3. Remplacer une ferme par une exploitation (2 bois, 1 blé, 1 mouton)");
                System.out.println("4. Échanger des ressources via un port (gratuit)");
                System.out.println("5. Échanger 3 ressources identiques contre une autre (gratuit)");
                System.out.println("6. Acheter un voleur (1 minerai, 1 bois, 1 blé)");
                System.out.println("7. Jouer le voleur (gratuit)");
                System.out.println("8. Terminer le tour");

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        System.out.println("Entrez la position pour construire une ferme (x y) :");
                        int x = scanner.nextInt();
                        int y = scanner.nextInt();
                        scanner.nextLine();
                        buildFarm(player, new Position(x, y));
                        break;
                    case 2:
                        System.out.println("Entrez la position pour construire un port (x y) :");
                        x = scanner.nextInt();
                        y = scanner.nextInt();
                        scanner.nextLine();
                        this.board.buildPort(player, new Position(x, y));
                        break;
                    case 3:
                        System.out.println("Entrez la position de la ferme à remplacer par une exploitation (x y) :");
                        x = scanner.nextInt();
                        y = scanner.nextInt();
                        scanner.nextLine();
                        break;
                    case 4:
                        System.out.println("Échange de ressources via un port.");
                        break;
                    case 5:
                        System.out.println("Échange de 3 ressources identiques contre une autre.");
                        break;
                    case 6:
                        buyThief(player);
                        break;
                    case 7:
                        useThief(player);
                        break;
                    case 8:
                        endTurn = true;
                        break;
                    default:
                        System.out.println("Choix invalide. Veuillez réessayer.");
                }
            }
        }
    }

    public void chooseAction(Player player) {
        if (Farm.canBuild(player)) {
            System.out.println("1. Construire une ferme (1 bois, 1 minerai)");
        }
        if (Port.canBuild(player)) {
            System.out.println("2. Construire un port (1 bois, 2 moutons)");
        }
        if (Farm.canEvolve(player)) {
            System.out.println("3. Remplacer une ferme par une exploitation (2 bois, 1 blé, 1 mouton)");
        }
        if (player.getAllBuildings().containsKey(Port.class)) {
            System.out.println("4. Échanger des ressources via un port (gratuit)");
        }
        if (player.canPlayerTrade()) {
            System.out.println("5. Échanger 3 ressources identiques contre une autre (gratuit)");
        }
        if (canBuyThief(player)) {
            System.out.println("6. Acheter un voleur (1 minerai, 1 bois, 1 blé)");
        }
        if (player.getAllResources().containsKey(Thief.class)) {
            System.out.println("7. Jouer le voleur (gratuit)");
        }

        Scanner scanner;
        int choice = scanner.nextInt();
        scanner.nextLine();
    }
}