package game_util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import game_util.Position; // Add this import statement

public class PositionTest {

    @Test
    public void testPositionInitialization() {
        // Crée une position avec des coordonnées spécifiques
        Position position = new Position(3, 5);
        assertEquals(3, position.getX());
        assertEquals(5, position.getY());
        
        // Crée une autre position avec des coordonnées différentes
        Position position2 = new Position(0, 0);
        assertEquals(0, position2.getX());
        assertEquals(0, position2.getY());
    }

    @Test
    public void testEqualsSameCoordinates() {
        // Vérifie que deux positions avec les mêmes coordonnées sont égales
        Position position1 = new Position(2, 4);
        Position position2 = new Position(2, 4);
        assertTrue(position1.equals(position2));
    }

    @Test
    public void testEqualsDifferentCoordinates() {
        // Vérifie que deux positions avec des coordonnées différentes ne sont pas égales
        Position position1 = new Position(1, 1);
        Position position2 = new Position(1, 2);
        Position position3 = new Position(2, 1);
        assertFalse(position1.equals(position2));
        assertFalse(position1.equals(position3));
    }

    @Test
    public void testEqualsDifferentObject() {
        // Vérifie que la méthode equals retourne false pour un objet d'un type différent
        Position position = new Position(3, 3);
        String notAPosition = "Not a Position";
        assertFalse(position.equals(notAPosition));
    }
}

