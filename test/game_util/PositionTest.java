package game_util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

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

    @Test
    public void testAskPositionValidInput() {
        // Simule une entrée utilisateur valide
        String simulatedInput = "4 7\n";
        System.setIn(new java.io.ByteArrayInputStream(simulatedInput.getBytes()));
        
        Position position = Position.askPosition();
        assertEquals(4, position.getX());
        assertEquals(7, position.getY());
    }

    @Test
    public void testAskPositionInvalidInputNonNumeric() {
        // Simule une entrée utilisateur non valide (non numérique)
        String simulatedInput = "a b\n";
        System.setIn(new java.io.ByteArrayInputStream(simulatedInput.getBytes()));

        Exception exception = assertThrows(NumberFormatException.class, () -> {
            Position.askPosition();
        });
        assertNotNull(exception);
    }

    @Test
    public void testAskPositionInvalidInputMissingCoordinates() {
        // Simule une entrée utilisateur non valide (coordonnées manquantes)
        String simulatedInput = "5\n";
        System.setIn(new java.io.ByteArrayInputStream(simulatedInput.getBytes()));

        Exception exception = assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
            Position.askPosition();
        });
        assertNotNull(exception);
    }

    @Test
    public void testAskPositionEmptyInput() {
        // Simule une entrée utilisateur vide
        String simulatedInput = "\n";
        System.setIn(new java.io.ByteArrayInputStream(simulatedInput.getBytes()));

        Exception exception = assertThrows(NumberFormatException.class, () -> {
            Position.askPosition();
        });
        assertNotNull(exception);
    }

    @Test
    public void testToString() {
        // Vérifie que la méthode toString retourne la représentation correcte
        Position position = new Position(3, 5);
        assertEquals("(3, 5)", position.toString());

        Position position2 = new Position(0, 0);
        assertEquals("(0, 0)", position2.toString());
    }

    @Test
    public void testEqualsSameInstance() {
        // Vérifie que la méthode equals retourne true pour la même instance
        Position position = new Position(4, 4);
        assertTrue(position.equals(position));
    }

    @Test
    public void testEqualsNullObject() {
        // Vérifie que la méthode equals retourne false pour un objet null
        Position position = new Position(2, 2);
        assertFalse(position.equals(null));
    }

    @Test
    public void testAskPositionBoundaryValues() {
        // Simule une entrée utilisateur avec des valeurs limites
        String simulatedInput = "0 0\n";
        System.setIn(new java.io.ByteArrayInputStream(simulatedInput.getBytes()));

        Position position = Position.askPosition();
        assertEquals(0, position.getX());
        assertEquals(0, position.getY());
    }

    @Test
    public void testAskPositionNegativeValues() {
        // Simule une entrée utilisateur avec des valeurs négatives
        String simulatedInput = "-3 -7\n";
        System.setIn(new java.io.ByteArrayInputStream(simulatedInput.getBytes()));

        Position position = Position.askPosition();
        assertEquals(-3, position.getX());
        assertEquals(-7, position.getY());
    }
}

