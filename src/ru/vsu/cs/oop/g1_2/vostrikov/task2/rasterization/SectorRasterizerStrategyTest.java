package ru.vsu.cs.oop.g1_2.vostrikov.task2.rasterization;

import org.junit.jupiter.api.Test;
import ru.vsu.cs.oop.g1_2.vostrikov.task2.color.RgbColor;
import ru.vsu.cs.oop.g1_2.vostrikov.task2.color.SolidColor;
import ru.vsu.cs.oop.g1_2.vostrikov.task2.geometry.AngleRange;
import ru.vsu.cs.oop.g1_2.vostrikov.task2.geometry.Circle;
import ru.vsu.cs.oop.g1_2.vostrikov.task2.geometry.Sector;

import static org.junit.jupiter.api.Assertions.*;

class SectorRasterizerStrategyTest {
    @Test void acceptsAnyColorStrategy() {
        Sector s = new Sector(new Circle(20, 20, 10), new AngleRange(0, 360));
        SectorRasterizer r = new SectorRasterizer(s, new SolidColor(new RgbColor(0x123456)));
        assertEquals(0x123456, r.colorAt(25, 25));
        int[] count = {0};
        r.rasterize((x, y, rgb) -> {
            assertEquals(0x123456, rgb);
            count[0]++;
        }, 40, 40);
        assertTrue(count[0] > 300); // площадь круга r=10 ≈ 317 пикселей
    }
}
