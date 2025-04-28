package game_util;

import java.util.Scanner;

/**
 * The Position class represents a position on the Othello board with x and y coordinates.
 * It provides methods to retrieve the coordinates and to compare two positions.
 */
public class Position {
    
    /* Declaration of attributes */
    
    private int X;
    private int Y;

    /* Declaration of constructors */

    /**
     * Constructs a new Position with the specified x and y coordinates.
     * @param X The x-coordinate of the position.
     * @param Y The y-coordinate of the position.
     */
    public Position(int X, int Y){
        this.X = X;
        this.Y = Y;
    }

    /**
     * Returns the x-coordinate of the position.
     * @return The x-coordinate of the position.
     */
    public int getX(){
        return this.X;
    }

    /**
     * Returns the y-coordinate of the position.
     * @return The y-coordinate of the position.
     */
    public int getY(){
        return this.Y;
    }

    /**
     * Compares this position to another object. Returns true if the other object is a Position with the same coordinates.
     * @param o The object to compare to.
     * @return true if the other object is a Position with the same coordinates, false otherwise.
     */
    public boolean equals(Object o){
        if (!(o instanceof Position))
            return false;
        //else
        Position other = (Position) o;
        return (this.getX() == other.getX()) && (this.getY() == other.getY());
    }

    /**
     * Returns a string representation of the position.
     * @return A string representation of the position.
     */
    public String toString() {
        return "(" + this.X + ", " + this.Y + ")";
    }

    public static Position askPosition() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the position (x y): ");
            String input = scanner.nextLine();
            String[] parts = input.split(" ");
            int x = Integer.parseInt(parts[0]);
            int y = Integer.parseInt(parts[1]);
            return new Position(x, y);
        }
    }

}
