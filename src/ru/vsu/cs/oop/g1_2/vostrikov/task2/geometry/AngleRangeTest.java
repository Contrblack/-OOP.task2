package ru.vsu.cs.oop.g1_2.vostrikov.task2.geometry;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AngleRangeTest {
    @Test void normalization() {
        AngleRange r = new AngleRange(370, -90);
        assertEquals(10.0, r.startDeg(), 1e-9);
        assertEquals(270.0, r.sweepDeg(), 1e-9);
        assertTrue(r.isReflex());
    }

    @Test void emptyRange() {
        AngleRange r = new AngleRange(0, 0);
        assertTrue(r.isEmpty());
        assertFalse(r.containsDirection(1, 0));
        assertFalse(r.containsDirection(0, 0));
    }

    @Test void fullCircle() {
        AngleRange r = new AngleRange(0, 400);
        assertTrue(r.isFullCircle());
        assertTrue(r.containsDirection(-1, -1));
        assertTrue(r.containsDirection(1, -1));
    }

    @Test void boundariesIncluded() {
        AngleRange r = new AngleRange(0, 90);
        assertTrue(r.containsDirection(1, 0));
        assertTrue(r.containsDirection(0, 1));
        assertFalse(r.containsDirection(0, -1));
    }

    @Test void fractionAlongSweep() {
        AngleRange r = new AngleRange(0, 90);
        assertEquals(0.0, r.fraction(1, 0), 1e-9);
        assertEquals(0.5, r.fraction(1, 1), 1e-9);
        assertEquals(1.0, r.fraction(0, 1), 1e-9);
    }
}