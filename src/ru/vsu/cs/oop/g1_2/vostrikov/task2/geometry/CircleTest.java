package ru.vsu.cs.oop.g1_2.vostrikov.task2.geometry;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CircleTest {
    @Test void containsBoundary() {
        Circle c = new Circle(0, 0, 10);
        assertTrue(c.contains(10, 0));
        assertFalse(c.contains(11, 0));
        assertFalse(c.contains(8, 8));
    }

    @Test void halfChord() {
        Circle c = new Circle(0, 0, 10);
        assertEquals(10, c.halfChord(0));
        assertEquals(0, c.halfChord(10));
        assertEquals(-1, c.halfChord(11));
    }

    @Test void negativeRadiusRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Circle(0, 0, -1));
    }

    @Test void zeroRadius() {
        Circle c = new Circle(3, 4, 0);
        assertTrue(c.contains(3, 4));
        assertFalse(c.contains(4, 4));
        assertEquals(0.0, c.distanceTo(3, 4), 1e-9);
    }
}
