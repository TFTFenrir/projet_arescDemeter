package game;

import game_util.*;
import game_util.actions.*;
import game_util.building.*;
import game_util.resource.*;
import java.util.*;

/**
 * class to represent the Ares game
 */
public class Ares extends Game {

    /**
     * attribute of the class
     */
    protected String objective;
    // Actions availables for the game ---------------------------------
    protected Actions buildArmyActions = new BuildArmyAction();
    protected Actions buildCampActions = new BuildCampAction();
    protected Actions buildPortActions = new BuildPortAction();
    protected Actions putWarriorInArmyOrInACampActions = new PutWarriorInArmyOrInACampAction();
    protected Actions add5WarriorsInArmyOrInACampActions = new Add5WarriorToTheStockAction();
    protected Actions attackANeighborActions = new AttackANeighborAction();
    protected Actions buySecretWeaponActions = new BuySecretWeaponAction();
    protected Actions tradeWithoutPortActions = new TradeWithoutPortAction();
    protected Actions NothingAction = new NothingAction();
    // ------------------------------------------------------------------
    protected Actions[] actions = {
        buildArmyActions,
        buildCampActions,
        buildPortActions,
        putWarriorInArmyOrInACampActions,
        add5WarriorsInArmyOrInACampActions,
        attackANeighborActions,
        buySecretWeaponActions,
        tradeWithoutPortActions,
        NothingAction
    };

    /** 
     * The constructor of the Ares game
     */
    public Ares(int width, int height, int nbPlayers){
        super(width, height, nbPlayers);
        this.objective = null;
    }

    /**
     * give us the objective of the game
     * @return the objective of the game
     */
    public String getObjective() {
        return this.objective;
    }

    /**
     * update the objective of the game
     */
    public void setObjective(String objective) {
        this.objective = chooseObjective();
    }

    /**
     * method to display the objective
     */
    public void displayObjective() {
        System.out.println("L'objectif de la partie est : " + this.objective);
    }

    /**
     * Give us the possible actions for the game
     * @return the possible actions for the game
     */
    public Actions[] getActions(){
        return this.actions;
    }

    /**
     * method to play a turn
     * @param player the player who plays
     * @param n the number of the turn
     * The method displays the player who plays and the actions possible
     */
    public void playATurn(Player player) {
        
        System.out.print("### Au tour de " + player.getName() + " ###\n");

        // Récolter les ressources du joueur et les afficher
        player.harvest(this.board);
        player.showRessources();
        // Afficher les actions possibles
        this.displayActions(player);
    
        Scanner sc = new Scanner(System.in);
        Actions action = null;
        int actionNumber = -1;
    
        // Redemander une action tant qu'elle ne peut pas être exécutée
        do {
            System.out.print("Entrez le numéro de l'action que vous voulez faire : ");
            if (sc.hasNextInt()) {
                actionNumber = sc.nextInt();
                if (actionNumber >= 0 && actionNumber < actions.length) {
                    action = this.actions[actionNumber];
                    if (!action.canBeExecuted(player,this.board)) {
                        System.out.println("Cette action ne peut pas être exécutée. Veuillez en choisir une autre.");
                    }
                } else {
                    System.out.println("Numéro d'action invalide. Veuillez entrer un numéro valide.");
                }
            } else {
                System.out.println("Entrée invalide. Veuillez entrer un numéro d'action.");
                sc.next(); // Consomme l'entrée invalide
            }
        } while (action == null || !action.canBeExecuted(player,this.board));
    
        // Si l'action nécessite une position
        if (actionNumber <= 5) {
            Position pos;
            do {
                System.out.println("Entrez la position où vous voulez " + action.toString() + " : ");
                int x = sc.nextInt();
                int y = sc.nextInt();
                pos = new Position(x, y);

                if (x < 0 || x >= this.board.getWidth() || y < 0 || y >= this.board.getHeight()) {
                    System.out.println("Position invalide. Les coordonnées pour la largeur doivent être comprises entre 0 et " + (this.board.getWidth() - 1) + ".");
                    System.out.println("Position invalide. Les coordonnées pour la hauteur doivent être comprises entre 0 et " + (this.board.getHeight() - 1) + ".");
                } else if (!action.canBeExecutedAt(this.board, pos, player)) {
                    System.out.println("Cette action ne peut pas être exécutée à cette position. Veuillez entrer une position valide.");
                } else {
                    action.execute(this.board, player, pos);

                    // Mettre à jour les bâtiments de la board
                    this.board.updateBuildings();

                    break;
                }

            } while (!action.canBeExecutedAt(this.board, pos, player));
        } else {
            // Exécuter l'action sans position
            Position pos = new Position(0, 0); // Position par défaut
            action.execute(this.board, player, pos);
        }
    }
    
    /**
     * method to display the actions possible for a player
     * @param player the player who plays
     */
    public void displayActions(Player player) {
        System.out.println("Actions possibles :");
        int numAction = 0;
        for (Actions action : actions) {
            if (action instanceof AttackANeighborAction){
                if (action.canBeExecuted(player, this.board)){
                    System.out.println(numAction + " : " + action.toString());
                }
            } 
            if (action.canBeExecuted(player,this.board)) {
                System.out.println(numAction + " : " + action.toString());
            }
            numAction++;
        }
    }
    
    /**
     * method to choose the objective of the game
     * @return the objective
     */
    public String chooseObjective() {
        List<String> objectives = new ArrayList<>();

        int boardWidth = this.board.getWidth();
        int boardHeight = this.board.getHeight();
        int conquestGoal = (int) ((Math.pow((boardHeight * boardWidth), 2)) * (1 / 9.0));

        objectives.add("Conquérir " + conquestGoal + " cases");
        objectives.add("Construire 3 bâtiments");
        objectives.add("Capturer 2 îles");
        objectives.add("Avoir 20 guerriers installés");

        int alea = (int) (Math.random() * objectives.size());
        return objectives.get(alea);
    }

    /**
     * method to calculate the score of a player
     * @param player the player
     */
    public void calculateScore(Player player){
        int score = 0;
        int boardSize = this.board.getWidth() * this.board.getHeight(); // Assuming the board is square, otherwise use board.getWidth() * board.getHeight()
        int conquestGoal = (int) ((Math.pow(boardSize, 2)) * (1 / 9));

        if (this.objective.equals("Conquérir " + conquestGoal + " cases")){
            score = this.board.getTilesByOwner(player).size();
        } else if (this.objective.equals("Construire 3 bâtiments")){
            score = player.countOfBuilding(); 
        // } else if (this.objective.equals("Capturer 2 îles")){
        //     score = this.board.getIslandsByOwner(player).size();
        } else if (this.objective.equals("Avoir 20 guerriers installés")){
            score = this.board.countOfWarriorInCampOrInArmyByPlayer(player);
        }
        player.addScore(score);
    }

    /**
     * method to know if a player is the winner
     * @return the winner
     */
    public Player isWinner(){
        Player winner = null;
        if (this.objective == null) {
            this.objective = this.chooseObjective(); // Ensure objective is initialized
        }
        int boardSize = this.board.getWidth() * this.board.getHeight(); // Assuming the board is square, otherwise use board.getWidth() * board.getHeight()
        int conquestGoal = boardSize / 9; // Corrected division
        
        for (int i = 0; i < this.nbPlayers; i++){
            if (this.objective.equals("Conquérir " + conquestGoal + " cases")){
                if (this.board.getTilesByOwner(this.players.get(i)).size() >= conquestGoal){
                    winner = this.players.get(i);
                }
            } else if (this.objective.equals("Construire 3 bâtiments")){
                if (this.players.get(i).countOfBuilding() >= 3){
                    winner = this.players.get(i);
                }
            // } else if (this.objective.equals("Capturer 2 îles")){
            //     if (this.countIslandsOwnedByOnePlayer(this.players.get(i)) >= 2){
            //         winner = this.players.get(i);
            //     }
            } else if (this.objective.equals("Avoir 20 guerriers installés")){
                if (this.board.countOfWarriorInCampOrInArmyByPlayer(this.players.get(i)) >= 20){
                    winner = this.players.get(i);
                }
            }
        }
        return winner;
    }

    /** 
     * méthpde pour compter le nombre d'iles appartenant à un seul jouer, c'est à dire qu'aucun dautre joueur ne doit être sur l'île
     * @param player le joueur
     * @return le nombre d'iles appartenant à un seul joueur
     */
    // public int countIslandsOwnedByOnePlayer(Player player){
    //     int count = 0;
    //     for (List<Position> pos : this.board.getIslandsByOwner(player)){
    //         boolean isOwnedByOther = false;
    //         for (Position position : pos) {
    //             if (this.board.getTile(position).getOwner() != player) {
    //                 isOwnedByOther = true;
    //                 break;
    //             }
    //         }
    //         if (isOwnedByOther) {
    //             continue; // Ignore cette île si elle est occupée par un autre joueur
    //         } else {
    //             count++;
    //         }
    //     }
    //     return count;
    // }


    public void startGame() {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < this.nbPlayers; i++) {
            this.players.get(i).addResource(new Warrior(), 1);
            this.players.get(i).addResource(new Wood(), 1);
            this.players.get(i).addResource(new Sheep(), 1);
            this.players.get(i).addResource(new Wheat(), 1);
    
            System.out.println(this.players.get(i).getName() + ", Entrez la position où vous voulez construire votre 1ère armée (ligne, colonne): ");
            Position pos;
            while (true) {
                try {
                    int x = sc.nextInt();
                    int y = sc.nextInt();
                    pos = new Position(x, y);
                    if (!actions[0].canBeExecutedAt(this.board, pos, this.players.get(i))) {
                        System.out.println("Position invalide. Veuillez entrer une position valide.");
                    } else {
                        break; // Position valide, on sort de la boucle
                    }
                } catch (IndexOutOfBoundsException e) {
                    System.out.println("Une erreur est survenue : " + e.getMessage());
                    System.out.println("Veuillez entrer une position valide dans les limites du plateau.");
                    sc.nextLine(); // Consomme l'entrée invalide
                } catch (InputMismatchException e) {
                    System.out.println("Entrée invalide. Veuillez entrer des entiers pour les coordonnées.");
                    sc.nextLine(); // Consomme l'entrée invalide
                }
            }
    
            actions[0].execute(this.board, this.players.get(i), pos);
            board.displayBoard();
        }
    
        for (int i = this.nbPlayers - 1; i >= 0; i--) {
            this.players.get(i).addResource(new Warrior(), 1);
            this.players.get(i).addResource(new Wood(), 1);
            this.players.get(i).addResource(new Sheep(), 1);
            this.players.get(i).addResource(new Wheat(), 1);
    
            System.out.println(this.players.get(i).getName() + ", Entrez la position où vous voulez construire votre 2e armée : ");
            Position pos;
            while (true) {
                try {
                    int x = sc.nextInt();
                    int y = sc.nextInt();
                    pos = new Position(x, y);
                    if (!actions[0].canBeExecutedAt(this.board, pos, this.players.get(i))) {
                        System.out.println("Position invalide. Veuillez entrer une position valide.");
                    } else {
                        break; // Position valide, on sort de la boucle
                    }
                } catch (IndexOutOfBoundsException e) {
                    System.out.println("Une erreur est survenue : " + e.getMessage());
                    System.out.println("Veuillez entrer une position valide dans les limites du plateau.");
                    sc.nextLine(); // Consomme l'entrée invalide
                } catch (InputMismatchException e) {
                    System.out.println("Entrée invalide. Veuillez entrer des entiers pour les coordonnées.");
                    sc.nextLine(); // Consomme l'entrée invalide
                }
            }
    
            actions[0].execute(this.board, this.players.get(i), pos);
            board.displayBoard();
        }
    
        for (int i = 0; i < this.nbPlayers; i++) {
            this.players.get(i).addResource(new Warrior(), 30);
        }
    }


    /**
     * method to check if a player can buy a secret weapon
     * @param player
     * @return true if the player can buy a secret weapon, false otherwise
     */
    public boolean canBuySecretWeapon(Player player) {
        return player.hasResource(new Ore(), 1) && player.hasResource(new Wood(), 1);
    }


    /**
     * If the player can buy a secret weapon, he buys it
     * @param player
     */
    public void buySecretWeapon(Player player){
        if (canBuySecretWeapon(player)){
            player.removeResource(new Ore(), 1);
            player.removeResource(new Wood(), 1);
            player.addResource(new SecretWeapon(), 1);
            System.out.println(player.getName() + " a acheté une arme secrète.");
        }
        else {
            System.out.println(player.getName() + " essaye d'acheter une arme secrète. Cependant, il n'a pas assez de ressources");
        }
    }


    /**
     * Method to check if a position is in range of a warrior
     */
    public boolean isInRangeOfWarrior(Player player, Position pos_warrior, Position pos_ennemie) {
        int boardSize = this.board.getWidth() * this.board.getHeight(); // Assuming the board is square, otherwise use board.getWidth() * board.getHeight()
        int range = (int) (boardSize * 0.2); //If you want to change the range of the warrior, change this value
        int distance = (int) Math.sqrt(Math.pow(pos_warrior.getX() - pos_ennemie.getX(), 2) + Math.pow(pos_warrior.getY() - pos_ennemie.getY(), 2));
        if (distance <= range) {
            return true;
        } else {
            return false;
        }
    }


    /**
     * Method to check if a position is in range of an army
     */
    public boolean isInRangeOfArmy(Player player, Position pos_army, Position pos_ennemie) {
        int boardSize = this.board.getWidth() * this.board.getHeight(); // Assuming the board is square, otherwise use board.getWidth() * board.getHeight()
        int range = (int) (boardSize * 0.4); //If you want to change the range of the army, change this value
        int distance = (int) Math.sqrt(Math.pow(pos_army.getX() - pos_ennemie.getX(), 2) + Math.pow(pos_army.getY() - pos_ennemie.getY(), 2));
        if (distance <= range) {
            return true;
        } else {
            return false;
        }
    }


    /**
     * Method to check if a player can attack an enemy
     * @param player the player who wants to attack
     * @param pos_joueur the position of the player
     * @param pos_ennemie the position of the enemy
     * @return true if the player can attack the enemy, false otherwise
     * */
    public boolean canAttack(Player player, Position pos_joueur, Position pos_ennemie){
        if (this.board.getTile(pos_joueur).getBuilding() instanceof Camp){
            return isInRangeOfWarrior(player, pos_joueur, pos_ennemie);
        } else if (this.board.getTile(pos_joueur).getBuilding() instanceof Army){
            return isInRangeOfArmy(player, pos_joueur, pos_ennemie);
        }
        return false;   
    }


    /**
    * Method to know the number of dices to throw
    * @param player the player who wants to attack
    * @param pos the position of the player
    * @param board the board of the game
    * @return the number of dices to throw
    */
    public int numberofDicesThrows(Player player, Position pos, Board board) {
        int nbWarriors = 0;
        if (board.getTile(pos).getBuilding() instanceof Camp) {
            Camp camp = (Camp) board.getTile(pos).getBuilding();
            nbWarriors = camp.getNbWarrior();
        } else if (board.getTile(pos).getBuilding() instanceof Army) {
            Army army = (Army) board.getTile(pos).getBuilding();
            nbWarriors = army.getNbWarrior();
        }

        if (nbWarriors >= 1 && nbWarriors <= 3) {
            return 1;
        } else if (nbWarriors >= 4 && nbWarriors <= 7) {
            return 2;
        } else if (nbWarriors > 7) {
            return 3;
        }
        return 0;
    }


    /**
    * Method to throw the dices
    * @param player the player who wants to attack
    * @param pos the position of the player
    * @return the result of the dices
    */
    public int throwDices(Player player, Position pos){
        int nbDices = numberofDicesThrows(player, pos, this.board);
        if (player.getAllResources().containsKey(new SecretWeapon())){
            nbDices += 1;
        }
        int result = 0;
        for (int i = 0; i < nbDices; i++){
            result += (int) (Math.random() * 6) + 1;
        }
        return result;
    }


    /**
     * Method to compare the dices of the player and the enemy
     * The player wins if his result is higher than the enemy's result
     * @param player the player who wants to attack
     * @param pos_joueur the position of the player
     * @param pos_ennemie the position of the enemy
     * @return true if the player wins, false otherwise
     */
    public boolean compareDices(Player player, Position pos_joueur, Position pos_ennemie){
        int result_player = throwDices(player, pos_joueur);
        int result_enemy = throwDices(this.board.getTile(pos_ennemie).getOwner(), pos_ennemie);
        if (result_player > result_enemy){
            return true;
        } else {
            return false;
        }
    }


    /**
     * Method to apply the result of the attack
     * @param player the player who wants to attack
     * @param pos_joueur the position of the player
     * @param pos_ennemie the position of the enemy
     * The method removes one warrior from the camp or the army of the enemy if the player wins
     * The method removes one warrior from the camp or the army of the player if the player loses
     */
    public void applyResultAttack(Player player, Position pos_joueur, Position pos_ennemie){
        if (compareDices(player, pos_joueur, pos_ennemie)){
            if (this.board.getTile(pos_ennemie).getBuilding() instanceof Camp){
                Camp camp = (Camp) this.board.getTile(pos_ennemie).getBuilding();
                camp.removeWarrior(1);
                if (camp.getNbWarrior() == 0){
                    this.board.getTile(pos_ennemie).setBuilding(null);
                }
            } else if (this.board.getTile(pos_ennemie).getBuilding() instanceof Army){
                Army army = (Army) this.board.getTile(pos_ennemie).getBuilding();
                army.removeWarrior(1);
                if (army.getNbWarrior() == 0){
                    this.board.getTile(pos_ennemie).setBuilding(null);
                }
            }
        } else {
            if (this.board.getTile(pos_joueur).getBuilding() instanceof Camp){
                Camp camp = (Camp) this.board.getTile(pos_joueur).getBuilding();
                camp.removeWarrior(1);
            } else if (this.board.getTile(pos_joueur).getBuilding() instanceof Army){
                Army army = (Army) this.board.getTile(pos_joueur).getBuilding();
                army.removeWarrior(1);
            }
        }
    }

    
    /**
     * Method to attack an enemy
     * @param player the player who wants to attack
     * @param pos_joueur the position of the player
     * @param pos_ennemie the position of the enemy
     * The method checks if the player can attack the enemy
     * If the player can attack the enemy, the method applies the result of the attack
     * If the player can't attack the enemy, the method displays a message
     * @return true if the player can attack the enemy, false otherwise
     * @throws Exception if the player can't attack the enemy
     * @throws IllegalArgumentException if the player is null
     * @throws NullPointerException if the position of the player or the enemy is null
     * @throws ClassCastException if the building of the player or the enemy is not a camp or an army
     * @throws ArrayIndexOutOfBoundsException if the position of the player or the enemy is out of bounds
     * @throws ArithmeticException if the player or the enemy has no warrior
     */
    public boolean attack(Player player, Position pos_joueur, Position pos_ennemie) throws Exception{
        if (player == null){
            throw new IllegalArgumentException("Le joueur n'est pas valide");
        }
        if (pos_joueur == null || pos_ennemie == null){
            throw new NullPointerException("Cette position n'est pas valide");
        }
        if (this.board.getTile(pos_joueur).getBuilding() == null || this.board.getTile(pos_ennemie).getBuilding() == null){
            throw new ClassCastException("Ce building est invalide");
        }
        if (this.board.getTile(pos_joueur).getBuilding() instanceof Camp || this.board.getTile(pos_joueur).getBuilding() instanceof Army){
            if (this.board.getTile(pos_ennemie).getBuilding() instanceof Camp || this.board.getTile(pos_ennemie).getBuilding() instanceof Army){
                if (canAttack(player, pos_joueur, pos_ennemie)){
                    applyResultAttack(player, pos_joueur, pos_ennemie);
                    return true;
                } else {
                    System.out.println("Vous ne pouvez pas attaquer l'ennemi");
                    return false;
                }
            } else {
                throw new ClassCastException("Le building de l'ennemi est invalide");
            }
        } else {
            throw new ClassCastException("Le building du joueur n'est pas valide");
        }
    }

}
