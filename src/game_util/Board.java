package game_util;

import game_util.building.*;
import game_util.resource.*;
import game_util.tile.*;
import game_util.tile.aquatique.*;
import game_util.tile.terrestre.*;
import java.util.*;

/**
 * class to represent the board of the game
 */
public class Board{
    
    /**
     * attributes of the class
     */
    protected int width;
    protected int height;
    public Tile[][] board;
    public static final int[][] DIRECTION = { {-1, -1}, {-1, 0}, {-1, 1}, {0, 1}, {1, 1}, {1, 0}, {1, -1}, {0, -1} };
    private List<List<Position>> islands = new ArrayList<>();

    /**
     * constructor of the class
     * @param size the size of the board
     * the board is a square
     */
    public Board(int width, int height) {
        this.width = width;
        this.height = height;
        this.board = new Tile[width][height];
    }

    /**
     * calculate the number of tiles of type sea in the board
     * @return the number of tiles of type sea in the board
     */
    public int numbersOfTilesSea(){
        return ((this.width * this.height)*2)/3;
    }
    
    /**
     * calculate the number of tiles of different type than sea in the board
     * @return the number of tiles of different type than sea in the board
     */
    public int numbersOfTileNotSea(){
        return (this.width * this.height) - numbersOfTilesSea() ;
    }

    /**
     * put a tile in the board
     * @param pos the position of the tile
     * @param tile the tile to put in the board
     */
    public void putTile(Position pos, Tile tile){
        this.board[pos.getX()][pos.getY()] = tile;
    }

    /**
     * get a tile in the board
     * @param pos the position of the tile
     * @return the tile in the board
     */
    public Tile getTile(Position pos){
        return this.board[pos.getX()][pos.getY()];
    }

    /**
     * get the size of the board
     * @return the size of the board
     */
    public int getWidth(){
        return this.width;
    }

    /**
     * get the height of the board
     * @return the height of the board
     */
    public int getHeight(){
        return this.height;
    }

    /**
     * get the size of the board
     * @return the size of the board
     */
    public int getSize(){
        return this.width * this.height;
    }

    /**
     * display the board
     */
    public void displayBoard() {
        for (int i = 0;i< this.width/2;i++){
            System.out.print("      ");
        }
        System.out.println("BOARD");
        for (int i = 0; i < this.width; i++) {
            for (int j = 0; j < this.height; j++) {
                System.out.print("┏━━━━━━━━");
            }
            System.out.println("┓");
            for (int j = 0; j < this.height; j++) {
                System.out.print("┃ ");
                if (this.board[i][j] instanceof Sea) {
                    System.out.print("🟦🟦🟦");
                    System.out.print(" ");
                } 
                else{ 
                this.board[i][j].displayTile();
                this.board[i][j].displayBuilding();
                this.board[i][j].displayOwner();
                System.out.print(" ");
                } 
            }
            System.out.println("┃");
            for (int j = 0; j < this.height; j++) {
                System.out.print("┗━━━━━━━━");
            }
            System.out.println("┛");
        }
    }

    /**
     * check if the position of the tile is valid
     * @param pos the position of the tile
     * @return true if the position of the tile is valid, else false
     */
    public boolean isValidPositionOfTile(Position pos){
        if (this.board[pos.getX()][pos.getY()] instanceof Aquatique){
            return true;
        }
        for (int[] direc : DIRECTION){
            int dx = direc[0] + pos.getX();
            int dy = direc[1] + pos.getY();
            if (dx >= 0 && dx < this.width && dy >= 0 && dy < this.height){
                if (this.board[dx][dy] instanceof Terrestrial){
                     return true;
                }
            }
        }
        return false;
    }

    /**
    * Chooses a random terrestrial tile from a predefined set of tile types.
    * @return a randomly chosen terrestrial tile (Field, Forest, Mountain, or Pasture)
    */
    public Tile choiceTerrestrialTile() {
        Random alea = new Random();
        int choice = alea.nextInt(4); // Corresponds to the 4 types of terrestrial tiles
        if (choice == 0) {
            return new Field();
        } else if (choice == 1) {
            return new Forest();
        } else if (choice == 2) {
            return new Mountain();
        } else {
            return new Pasture();
        }
    }


    /**
     * generate a list of tiles to put in the board after
     * @return the list of tiles to put in the board
     */
    public Tile[] generateListOfTilesTerrestrial(){
        int nbTerre = this.numbersOfTileNotSea();
        Tile[] tiles = new Tile[nbTerre];
        for (int i = 0; i < nbTerre ; i++){
            tiles[i] = choiceTerrestrialTile();
        }
        return tiles;
    }
    
    /**
     * generate the board
     * @return true if the board generated is valid, else false
     */
    public boolean fillBoard(){
        for (int i = 0; i < this.width; i++){
            for (int j = 0; j < this.height; j++){
                this.board[i][j] = new Sea();
            }
        }
        return true;
    }

    /**
     * generate the board
     * @return true if the board generated is valid, else false
     */
    public boolean generateBoard() {
        Tile[] tiles = this.generateListOfTilesTerrestrial();
        int index = 0;
        this.fillBoard(); // Fill the board with sea tiles
    
        while (index < tiles.length) {
            int x = (int) (Math.random() * this.width);
            int y = (int) (Math.random() * this.height);
            Position pos = new Position(x, y);
    
            if (this.board[x][y] instanceof Sea) {
                this.board[x][y] = tiles[index];
    
                if (!this.isValidPositionOfTile(pos)) {
                    // essayer de replacer la même tuile ailleurs
                    boolean placed = false;
                    int attempts = 0;
    
                    while (!placed && attempts < 8) {
                        int dir = (int) (Math.random() * 8);
                        int newX = x + DIRECTION[dir][0];
                        int newY = y + DIRECTION[dir][1];
    
                        if (newX >= 0 && newX < this.width && newY >= 0 && newY < this.height) {
                            if (this.board[newX][newY] instanceof Sea) {
                                Tile newTile = this.choiceTerrestrialTile();
                                this.board[newX][newY] = newTile;
                                placed = true;
                            }
                        }
                        attempts++;
                    }
    
                    // Si on n'a pas réussi à replacer, on laisse la tuile initiale
                }
    
                index++; // On n'incrémente qu'une seule fois
            }
        }
        return true;
    }
    

    /**
     * get the tiles of the board that belong to a specific player
     * @param owner the player whose tiles we want to get
     * @return the tiles of the board that belong to a specific player
     */
    public List<Position> getTilesByOwner(Player owner) {
        List<Position> tilesByOwner = new ArrayList<>();
    
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                Tile tile = board[i][j];
    
                if (tile == null || tile instanceof Sea) {
                    continue; // On ignore les cases nulles ou marines
                }
    
                Player tileOwner = tile.getOwner();
    
                if (owner == null) {
                    if (tileOwner == null) {
                        tilesByOwner.add(new Position(i, j));
                    }
                } else {
                    if (owner.equals(tileOwner)) {
                        tilesByOwner.add(new Position(i, j));
                    }
                }
            }
        }
        return tilesByOwner;
    }

    /**
     * Display the tiles of the board that belong to a specific player
     * @param owner the player whose tiles we want to display
     * @return void
    */
    public void displayTilesByOwner(Player owner) {
        List<Position> tilesByOwner = getTilesByOwner(owner);
        if (owner == null) {
            System.out.println("Les tuiles sans propriétaire sont : ");
        } else {
            System.out.println("Les tuiles appartenant à " + owner.getName() + " sont : ");
        }
        for (Position pos : tilesByOwner) {
            System.out.print(pos + " ");
        }
        System.out.println();
    }

    
    /**
     * set the owner of a tile
     * @param pos the position of the tile
     * @param player the player who will be the owner of the tile
     */        
    public void setTileOwner(Position pos, Player player) {
        this.board[pos.getX()][pos.getY()].setOwner(player);
    }

    /**
     * set the building of a tile
     * @param pos the position of the tile
     * @param building the building to put on the tile
     */
    public void setTileBuilding(Position pos, Building building) {
        this.board[pos.getX()][pos.getY()].setBuilding(building);
    }
    
    /**
     * build a farm
     * @param player the player who want to build the farm
     * @param pos the position of the farm
     */
    public void buildFarm(Player player, Position pos) {
        Farm farm = new Farm();
        Resource wood = new Wood();
        Resource ore = new Ore();
        if (farm.canBuild(player) && farm.canBuildAt(this, pos)) {
            player.removeResource(wood, 1);
            player.removeResource(ore, 1);
            this.setTileOwner(pos, player);
            this.setTileBuilding(pos, farm);
            player.addBuilding(farm, 1);
            System.out.println(player.getName() + " a construit une ferme à la position " + pos);
        } else {
            System.out.println("Impossible de construire une ferme à la position " + pos);
        }
    }

    /**
     * upgrade the farm of a player into an exploitation at a specific position
     * @param player the player who wants to upgrade his farm
     * @param pos the position of the farm
     * @return void
     **/
    public void upgradeFarm(Player player, Position pos){
        Exploitation exploitation = new Exploitation();
        if (exploitation.canUpgrade(this, pos, player)){
            player.removeResource(new Wood(), Exploitation.nbMinToBuildExploitationWood);
            player.removeResource(new Wheat(), Exploitation.nbMinToBuildExploitationWheat);
            player.removeResource(new Sheep(), Exploitation.nbMinToBuildExploitationSheep);
            this.setTileBuilding(pos, exploitation);
            System.out.println(player.getName() + " a amélioré sa ferme en exploitation à la position " + pos);
        }
        else {
            System.out.println("Impossible d'améliorer la ferme en exploitation à la position " + pos);
            System.out.println(player.getAllResources().toString());
            System.out.println(player.getAllBuildings().toString());
        }
    }

    
    
    /**
     * build a camp
     * @param player the player who want to build the army
     * @param pos the position of the army
     * @return true if the army is built, else false
     */
    public void buildArmy(Player player, Position pos) {
        Tile tile = getTile(pos);
    
        // Vérifie que le joueur est bien propriétaire de la tuile
        if (tile.getOwner() != player) {
            System.out.println("Erreur : le joueur n'est pas propriétaire de la tuile !");
            return;
        }
    
        // Vérifie que la tuile est vide (pas déjà un bâtiment)
        if (tile.getBuilding() != null) {
            System.out.println("Erreur : la tuile a déjà un bâtiment !");
            return;
        }
    
        // Vérifie que le joueur a assez de ressources pour construire une armée
        if (player.hasResource(new Wood(), Army.nbMinToBuildArmyWood)
            && player.hasResource(new Wheat(), Army.nbMinToBuildArmyWheat)
            && player.hasResource(new Sheep(), Army.nbMinToBuildArmySheep)) {
    
            // Consomme les ressources nécessaires
            player.removeResource(new Wood(), Army.nbMinToBuildArmyWood);
            player.removeResource(new Wheat(), Army.nbMinToBuildArmyWheat);
            player.removeResource(new Sheep(), Army.nbMinToBuildArmySheep);
    
            // Construit une Armée sur la tuile
            setTileBuilding(pos, new Army());
    
            System.out.println(player.getName() + " a construit une armée à " + pos);
        } else {
            System.out.println("Erreur : ressources insuffisantes pour construire une armée !");
        }
    }
    

    /**
     * build a Port at the given position
     * @param player the player who want to build the port
     * @param pos the position of the port
     * @return true if the port is built, else false
     */
    public boolean buildPort(Player player, Position pos){
        Port port = new Port();
        if (port.canBuild(player) ){
            player.removeResource(new Sheep(), Port.nbMinSheepToBuildPort);
            player.removeResource(new Wood(), Port.nbMinWoodToBuildPort);
            this.setTileOwner(pos, player); // Set the owner of the tile
            this.setTileBuilding(pos, port);
            player.addBuilding(port, 1);
            System.out.println(player.getName() + " a construit un port à la position " + pos);
            return true;
        }
        System.out.println("Impossible de construire un port à la position " + pos);
        return false;
    }

    /**
     * upgrade the army of a player at a specific position
     * @param player the player who wants to upgrade his army
     * @param pos the position of the army
     * @return void
     **/
    public void upgradeArmy(Player player, Position pos){
        Camp camp = new Camp();
        if (camp.canUpgrade(this, pos, player) && this.getTile(pos).getBuilding() instanceof Army) {
            player.removeResource(new Wood(), Camp.nbMinToBuildCampWood);
            player.removeResource(new Ore(), Camp.nbMinToBuildCampOre);
            this.setTileBuilding(pos, camp);
            System.out.println(player.getName() + " a amélioré son armée en camp à la position " + pos);
        }
        else {
            System.out.println("Impossible d'améliorer l'armée en camp à la position " + pos);
            System.out.println(player.getAllResources().toString());
            System.out.println(player.getAllBuildings().toString());
        }
    }


    
    /**
     * Defines the set of islands that make up the board
     * An island is defined by a set of adjacent land tiles surrounded by water tiles
     * Only land tiles are considered, and they must all be considered as a single island
     * Only the Board and Tile class functions are to be used
     * If a land tile is adjacent to a land tile that is already considered, it must be considered as part of the same island
     * If a building is present on a land tile, the island is considered to belong to the player who owns the building
     * @return the set of islands that make up the board
     */
    public List<List<Position>> getIslands(){
        List<List<Position>> islands = new ArrayList<>();
        boolean[][] visited = new boolean[this.width][this.height];
        for (int i = 0; i < this.width; i++){
            for (int j = 0; j < this.height; j++){
                if (this.board[i][j] instanceof Terrestrial && !visited[i][j]){
                    List<Position> island = new ArrayList<>();
                    Queue<Position> queue = new LinkedList<>();
                    queue.add(new Position(i,j));
                    visited[i][j] = true;
                    while (!queue.isEmpty()){
                        Position current = queue.poll();
                        island.add(current);
                        for (int[] direc : DIRECTION){
                            int dx = direc[0] + current.getX();
                            int dy = direc[1] + current.getY();
                            if (dx >= 0 && dx < this.width && dy >= 0 && dy < this.height){
                                if (this.board[dx][dy] instanceof Terrestrial && !visited[dx][dy]){
                                    queue.add(new Position(dx,dy));
                                    visited[dx][dy] = true;
                                }
                            }
                        }
                    }
                    islands.add(island);
                }
            }
        }
        return islands;
    }

    public void addIsland(List<Position> island) {
        islands.add(island);
    }

    /**
     * get the islands of the board that belong to a specific player
     * @param player the player whose islands we want to get
     * @return the islands of the board that belong to a specific player
     */
    public List<List<Position>> getIslandsByOwner(Player player){
        boolean[][] visited = new boolean[this.width][this.height];
        for (int i = 0; i < this.width; i++){
            for (int j = 0; j < this.height; j++){
                if (this.board[i][j] instanceof Terrestrial && !visited[i][j] && this.board[i][j].getOwner() == player){
                    List<Position> island = new ArrayList<>();
                    Queue<Position> queue = new LinkedList<>();
                    queue.add(new Position(i,j));
                    visited[i][j] = true;
                    while (!queue.isEmpty()){
                        Position current = queue.poll();
                        island.add(current);
                        for (int[] direc : DIRECTION){
                            int dx = direc[0] + current.getX();
                            int dy = direc[1] + current.getY();
                            if (dx >= 0 && dx < this.width && dy >= 0 && dy < this.height){
                                if (this.board[dx][dy] instanceof Terrestrial && !visited[dx][dy] && this.board[dx][dy].getOwner() == player){
                                    queue.add(new Position(dx,dy));
                                    visited[dx][dy] = true;
                                }
                            }
                        }
                    }
                    islands.add(island);
                }
            }
        }
        return islands;
    }
    
    /**
     * get the number of buildings of a player
     * @param player the player whose buildings we want to get
     * @return the number of buildings of a player
     */
    public int countOfWarriorInCampOrInArmyByPlayer(Player player){
        int count = 0;
        for (int i = 0; i < this.width; i++){
            for (int j = 0; j < this.height; j++){
                if (this.board[i][j] != null && this.board[i][j].getOwner() == player) {
                    if (this.board[i][j].getBuilding() instanceof Army) {
                        count += ((Army) this.board[i][j].getBuilding()).getNbWarrior(); 
                    } else if (this.board[i][j].getBuilding() instanceof Camp) {
                        count += ((Camp) this.board[i][j].getBuilding()).getNbWarrior();
                    }
                }
            }
        }
        return count;
    }

    /**
    * get the list of neighbors of a tile at a specific position
    * @param pos the position of the tile
    * @param range the range within which to find neighbors
    * @return the list of neighbors of a tile at a specific position
    */
    public List<Position> getNeighborsWithinRange(Position pos, int range) {
       List<Position> neighbors = new ArrayList<>();
       for (int i = -range; i <= range; i++) {
           for (int j = -range; j <= range; j++) {
               if (i == 0 && j == 0) {
                   continue;
               }
               int newX = pos.getX() + i;
               int newY = pos.getY() + j;
               if (newX >= 0 && newX < this.width && newY >= 0 && newY < this.height) {
                   neighbors.add(new Position(newX, newY));
               }
           }
       }
       return neighbors;
    }   

    /**
     * Get the list of players in the game
     * @return the list of players in the game
     */
    public List<Player> getPlayers() {
        Set<Player> players = new HashSet<>();
        for (int i = 0; i < this.width; i++) {
            for (int j = 0; j < this.height; j++) {
                if (this.board[i][j] != null) {
                    Player owner = this.board[i][j].getOwner();
                    if (owner != null) {
                        players.add(owner);
                    }
                }
            }
        }
        return new ArrayList<>(players);
    }

    // /**
    // * Attribue le propriétaire d'une tuile à toutes les tuiles de la même île.
    // * @param pos La position de la tuile de référence.
    // * @param player Le joueur à attribuer comme propriétaire.
    // */
    // public void setOwnerForIsland(Position pos, Player player) {
    //    // Obtenir toutes les îles
    //    List<List<Position>> islands = this.getIslands();

    //    // Trouver l'île contenant la position donnée
    //    for (List<Position> island : islands) {
    //        if (island.contains(pos)) {
    //            // Attribuer le propriétaire à toutes les tuiles de l'île
    //            for (Position tilePos : island) {
    //                this.setTileOwner(tilePos, player);
    //            }
    //            break;
    //        }
    //    }
    // }   

    public void updateBuildings(){
        for (int i = 0; i < this.width; i++) {
            for (int j = 0; j < this.height; j++) {
                Tile tile = this.board[i][j];
                if (tile.getBuilding() instanceof Army && ((Army) tile.getBuilding()).getNbWarrior() == 6) {
                    // Mettre à jour le bâtiment en camp avec 1 warrior dans le camp
                    Camp camp = new Camp();
                    camp.setNbWarrior(1); // Mettre à jour le nombre de guerriers dans le camp
                    tile.setBuilding(camp); // Remplacer le bâtiment actuel par le camp
                    tile.setOwner(tile.getOwner()); // Conserver le propriétaire du bâtiment
                    System.out.println("L'armée à la position " + new Position(i, j) + " a été mise à niveau en camp avec 1 guerrier.");
                }
            }
        }
    }

}
