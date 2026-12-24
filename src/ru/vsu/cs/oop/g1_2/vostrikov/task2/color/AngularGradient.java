package ru.vsu.cs.oop.g1_2.vostrikov.task2.color;

import ru.vsu.cs.oop.g1_2.vostrikov.task2.geometry.AngleRange;
import ru.vsu.cs.oop.g1_2.vostrikov.task2.geometry.Circle;

import java.util.Objects;

//Угловая интерполяция:
public final class AngularGradient implements ColorInterpolator {
    private final Circle circle;
    private final AngleRange angles;
    private final int startRgb, endRgb;

    public AngularGradient(Circle circle, AngleRange angles, RgbColor start, RgbColor end) {
        this.circle = Objects.requireNonNull(circle, "circle");
        this.angles = Objects.requireNonNull(angles, "angles");
        this.startRgb = Objects.requireNonNull(start, "start").toRgb();
        this.endRgb = Objects.requireNonNull(end, "end").toRgb();
    }

    @Override
    public int colorAt(int x, int y) {
        double t = angles.fraction(x - circle.x(), y - circle.y());
        return RgbColor.lerpRgb(startRgb, endRgb, t);
    }
}