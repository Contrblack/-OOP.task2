package ru.vsu.cs.oop.g1_2.vostrikov.task2.rasterization;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SectorRasterizerTest {

    private static SectorRasterizer sector(int xc, int yc, int r, double a0, double sw) {
        return new SectorRasterizer(xc, yc, r, a0, sw, 0x000000, 0xFFFFFF);
    }

    @Test void quarter() {
        var s = sector(0, 0, 10, 0, 90);
        assertTrue(s.contains(0, 0));
        assertTrue(s.contains(5, 5));
        assertFalse(s.contains(-5, 5));
        assertFalse(s.contains(5, -5));
        assertFalse(s.contains(-5, -5));
    }

    @Test void radiiBoundaryIncluded() {
        var s = sector(0, 0, 10, 45, 45);
        assertTrue(s.contains(7, 7));
        assertTrue(s.contains(0, 10));
        assertFalse(s.contains(10, 0));
    }

    @Test void outsideRadius() {
        var s = sector(0, 0, 10, 0, 360);
        assertTrue(s.contains(10, 0));
        assertFalse(s.contains(11, 0));
        assertFalse(s.contains(8, 8));
    }

    @Test void reflexSector() {
        var s = sector(0, 0, 10, 0, 270);
        assertTrue(s.contains(5, 5));
        assertTrue(s.contains(-5, -5));
        assertTrue(s.contains(-5, 5));
        assertFalse(s.contains(5, -5));
    }

    @Test void halfDisk() {
        var s = sector(0, 0, 10, 90, 180);
        assertTrue(s.contains(-5, 0));
        assertTrue(s.contains(0, 10));
        assertTrue(s.contains(0, -10));
        assertFalse(s.contains(5, 1));
    }

    @Test void crossingZeroAngle() {
        var s = sector(0, 0, 10, 330, 60);
        assertTrue(s.contains(10, 0));
        assertTrue(s.contains(9, -2));
        assertTrue(s.contains(9, 2));
        assertFalse(s.contains(7, -7));
        assertFalse(s.contains(-10, 0));
    }

    @Test void fullCircle() {
        var s = sector(0, 0, 10, 123, 360);
        assertTrue(s.contains(7, 7));
        assertTrue(s.contains(-7, 7));
        assertTrue(s.contains(7, -7));
        assertTrue(s.contains(-7, -7));
    }

    @Test void degenerateCases() {
        assertFalse(sector(0, 0, 10, 0, 0).contains(0, 0));
        assertFalse(sector(0, 0, -5, 0, 360).contains(0, 0));
        var point = sector(3, 4, 0, 0, 90);
        assertTrue(point.contains(3, 4));
        assertFalse(point.contains(4, 4));
    }

    @Test void negativeSweepNormalized() {
        var s = sector(0, 0, 10, 0, -90);
        assertTrue(s.contains(-5, -5));
        assertFalse(s.contains(5, -5));
    }

    @Test void radialInterpolation() {
        var s = sector(0, 0, 10, 0, 360);
        assertEquals(0x000000, s.colorAt(0, 0));
        assertEquals(0x808080, s.colorAt(5, 0));
        assertEquals(0xFFFFFF, s.colorAt(10, 0));
        assertEquals(0xFFFFFF, s.colorAt(50, 0));
    }
}