package ru.vsu.cs.oop.g1_2.vostrikov.task2.rasterization;

import ru.vsu.cs.oop.g1_2.vostrikov.task2.color.ColorInterpolator;
import ru.vsu.cs.oop.g1_2.vostrikov.task2.geometry.Bounds;
import ru.vsu.cs.oop.g1_2.vostrikov.task2.geometry.Shape;

import java.util.Objects;


public final class ShapeRasterizer implements Rasterizer {
    private final Shape shape;
    private final ColorInterpolator colors;

    public ShapeRasterizer(Shape shape, ColorInterpolator colors) {
        this.shape = Objects.requireNonNull(shape, "shape");
        this.colors = Objects.requireNonNull(colors, "colors");
    }

    @Override
    public void rasterize(PixelWriter writer, int width, int height) {
        Bounds b = shape.bounds().clip(width, height);
        if (b.isEmpty()) return;
        for (int y = b.yMin(); y <= b.yMax(); y++) {
            for (int x = b.xMin(); x <= b.xMax(); x++) {
                if (shape.contains(x, y)) {
                    writer.setPixel(x, y, colors.colorAt(x, y));
                }
            }
        }
    }
}