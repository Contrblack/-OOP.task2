package ru.vsu.cs.oop.g1_2.vostrikov.task2.color;

import ru.vsu.cs.oop.g1_2.vostrikov.task2.geometry.Circle;

import java.util.Objects;

//t = dist / r, от центра к краю
public final class RadialGradient implements ColorInterpolator {
    private final Circle circle;
    private final int innerRgb, outerRgb;

    public RadialGradient(Circle circle, RgbColor inner, RgbColor outer) {
        this.circle = Objects.requireNonNull(circle, "circle");
        this.innerRgb = Objects.requireNonNull(inner, "inner").toRgb();
        this.outerRgb = Objects.requireNonNull(outer, "outer").toRgb();
    }

    @Override
    public int colorAt(int x, int y) {
        if (circle.radius() == 0) return innerRgb;
        double t = Math.min(1.0, circle.distanceTo(x, y) / circle.radius());
        return RgbColor.lerpRgb(innerRgb, outerRgb, t);
    }
}