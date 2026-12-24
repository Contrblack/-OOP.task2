package ru.vsu.cs.oop.g1_2.vostrikov.task2.rasterization;

import org.junit.jupiter.api.Test;
import ru.vsu.cs.oop.g1_2.vostrikov.task2.color.RgbColor;
import ru.vsu.cs.oop.g1_2.vostrikov.task2.color.SolidColor;
import ru.vsu.cs.oop.g1_2.vostrikov.task2.geometry.Bounds;
import ru.vsu.cs.oop.g1_2.vostrikov.task2.geometry.Shape;

import static org.junit.jupiter.api.Assertions.*;

class ShapeRasterizerTest {
    @Test void rasterizesAnyShape() {
        Shape square = new Shape() {
            @Override public boolean contains(int x, int y) {
                return x >= 2 && x <= 4 && y >= 2 && y <= 4;
            }
            @Override public Bounds bounds() { return new Bounds(2, 2, 4, 4); }
        };
        boolean[][] painted = new boolean[8][8];
        new ShapeRasterizer(square, new SolidColor(new RgbColor(0xFF0000)))
                .rasterize((x, y, rgb) -> painted[y][x] = true, 8, 8);
        assertTrue(painted[3][3]);
        assertFalse(painted[1][1]);
        assertFalse(painted[5][5]);
    }

    @Test void clippedToCanvas() {
        Shape big = new Shape() {
            @Override public boolean contains(int x, int y) { return true; }
            @Override public Bounds bounds() { return new Bounds(-5, -5, 20, 20); }
        };
        CountingPixelWriter counter = new CountingPixelWriter((x, y, rgb) -> { });
        new ShapeRasterizer(big, new SolidColor(new RgbColor(0xFFFFFF)))
                .rasterize(counter, 4, 4);
        assertEquals(16, counter.count());
    }
}
