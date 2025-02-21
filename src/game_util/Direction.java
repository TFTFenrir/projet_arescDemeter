package game_util;

/**
 * The Direction class represents a direction in which a pawn can move on the Othello board.
 * It includes the x and y coordinates of the direction, as well as predefined constants for all possible directions.
 */
public class Direction{

    /* Declaration of attributes */

    private final int directionX;
    private final int directionY;

    /**
     * Constructor to initialize the direction with specified x and y coordinates.
     * @param directionX The x-coordinate of the direction.
     * @param directionY The y-coordinate of the direction.
     */
    public Direction(int directionX,  int directionY){
        this.directionX = directionX;
        this.directionY = directionY;
    }

    /**
     * Returns the x-coordinate of the direction.
     * @return The x-coordinate of the direction.
     */
    public int getDirectionX(){
        return this.directionX;
    }

    /**
     * Returns the y-coordinate of the direction.
     * @return The y-coordinate of the direction.
     */
    public int getDirectionY(){
        return this.directionY;
    }

    /**
     * A table of all possible directions on the Othello board.
     */
    public static final Direction[] ALL_DIRECTIONS = {
        new Direction(-1, 0), // Up
        new Direction(1, 0),  // Down
        new Direction(0, -1), // Left
        new Direction(0, 1),  // Right
        new Direction(-1, -1), // Up-Left
        new Direction(-1, 1),  // Up-Right
        new Direction(1, -1),  // Down-Left
        new Direction(1, 1)    // Down-Right
    };

    /**
     * Returns an array of all possible directions.
     * @return A table of all directions.
     */
    public static Direction[] getAllDirections(){
        return ALL_DIRECTIONS;
    }
    
}