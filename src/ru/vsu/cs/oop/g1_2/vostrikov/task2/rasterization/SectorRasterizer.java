package ru.vsu.cs.oop.g1_2.vostrikov.task2.rasterization;

import ru.vsu.cs.oop.g1_2.vostrikov.task2.color.ColorInterpolator;
import ru.vsu.cs.oop.g1_2.vostrikov.task2.color.RadialGradient;
import ru.vsu.cs.oop.g1_2.vostrikov.task2.color.RgbColor;
import ru.vsu.cs.oop.g1_2.vostrikov.task2.geometry.AngleRange;
import ru.vsu.cs.oop.g1_2.vostrikov.task2.geometry.Bounds;
import ru.vsu.cs.oop.g1_2.vostrikov.task2.geometry.Circle;
import ru.vsu.cs.oop.g1_2.vostrikov.task2.geometry.Sector;

import java.util.Objects;

/**
 * Заполнение сектора окружности. Фасад над геометрией (Sector) и стратегией
 * раскраски (ColorInterpolator). Единственная операция рисования — PixelWriter.
 * Оптимизация: перебираются только хорды круга, внутри хорды — угловая проверка;
 * координаты обрезаются краями холста.
 */
public final class SectorRasterizer implements Rasterizer {
    private final Sector sector;
    private final ColorInterpolator colors;
    private final boolean valid;

    // радиальная интерполяция от центра к краю
    public SectorRasterizer(int xc, int yc, int r,
                            double startAngleDeg, double sweepDeg,
                            int centerColor, int edgeColor) {
        this(new Sector(new Circle(xc, yc, Math.max(0, r)),
                        new AngleRange(startAngleDeg, sweepDeg)),
                new RadialGradient(new Circle(xc, yc, Math.max(0, r)),
                        new RgbColor(centerColor), new RgbColor(edgeColor)),
                r >= 0);
    }

    public SectorRasterizer(Sector sector, ColorInterpolator colors) {
        this(sector, colors, true);
    }

    private SectorRasterizer(Sector sector, ColorInterpolator colors, boolean radiusValid) {
        this.sector = Objects.requireNonNull(sector, "sector");
        this.colors = Objects.requireNonNull(colors, "colors");
        this.valid = radiusValid && !sector.angles().isEmpty();
    }

    public boolean contains(int x, int y) {
        return valid && sector.contains(x, y);
    }

    public int colorAt(int x, int y) {
        return colors.colorAt(x, y);
    }

    @Override
    public void rasterize(PixelWriter writer, int width, int height) {
        if (!valid) return;
        Circle c = sector.circle();
        AngleRange angles = sector.angles();
        Bounds b = sector.bounds().clip(width, height);
        if (b.isEmpty()) return;

        for (int y = b.yMin(); y <= b.yMax(); y++) {
            int half = c.halfChord(y);
            if (half < 0) continue;
            int xMin = Math.max(b.xMin(), c.x() - half);
            int xMax = Math.min(b.xMax(), c.x() + half);
            for (int x = xMin; x <= xMax; x++) {
                if (angles.containsDirection(x - c.x(), y - c.y())) {
                    writer.setPixel(x, y, colors.colorAt(x, y));
                }
            }
        }
    }
}
