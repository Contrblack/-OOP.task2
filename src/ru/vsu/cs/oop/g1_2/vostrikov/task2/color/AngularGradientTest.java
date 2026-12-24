package ru.vsu.cs.oop.g1_2.vostrikov.task2.color;

import org.junit.jupiter.api.Test;
import ru.vsu.cs.oop.g1_2.vostrikov.task2.geometry.AngleRange;
import ru.vsu.cs.oop.g1_2.vostrikov.task2.geometry.Circle;

import static org.junit.jupiter.api.Assertions.*;

class AngularGradientTest {
    @Test void interpolatesAlongSweep() {
        AngularGradient g = new AngularGradient(
                new Circle(0, 0, 10), new AngleRange(0, 90),
                new RgbColor(0x000000), new RgbColor(0xFFFFFF));
        assertEquals(0x000000, g.colorAt(10, 0));
        assertEquals(0x808080, g.colorAt(7, 7));
        assertEquals(0xFFFFFF, g.colorAt(0, 10));
    }
}
