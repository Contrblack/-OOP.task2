package ru.vsu.cs.oop.g1_2.vostrikov.task2.color;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RgbColorTest {
    @Test void packingAndChannels() {
        RgbColor c = new RgbColor(0x123456);
        assertEquals(0x12, c.red());
        assertEquals(0x34, c.green());
        assertEquals(0x56, c.blue());
        assertEquals(0x123456, c.toRgb());
    }

    @Test void clampsChannels() {
        RgbColor c = new RgbColor(300, -20, 128);
        assertEquals(255, c.red());
        assertEquals(0, c.green());
        assertEquals(128, c.blue());
    }

    @Test void lerpEndpointsAndMiddle() {
        assertEquals(0x000000, RgbColor.lerpRgb(0x000000, 0xFFFFFF, 0.0));
        assertEquals(0xFFFFFF, RgbColor.lerpRgb(0x000000, 0xFFFFFF, 1.0));
        assertEquals(0x808080, RgbColor.lerpRgb(0x000000, 0xFFFFFF, 0.5));
    }

    @Test void lerpClampsT() {
        assertEquals(0x000000, RgbColor.lerpRgb(0x000000, 0xFFFFFF, -1.0));
        assertEquals(0xFFFFFF, RgbColor.lerpRgb(0x000000, 0xFFFFFF, 2.0));
    }

    @Test void equalsAndHashCode() {
        assertEquals(new RgbColor(0xAABBCC), new RgbColor(0xAA, 0xBB, 0xCC));
        assertEquals(new RgbColor(0xAABBCC).hashCode(), new RgbColor(0xAABBCC).hashCode());
    }
}
