package ru.vsu.cs.oop.g1_2.vostrikov.task2.geometry;

import java.util.Objects;

// Сектор круга: композиция круга и углового диапазона
public final class Sector implements Shape {
    private final Circle circle;
    private final AngleRange angles;

    public Sector(Circle circle, AngleRange angles) {
        this.circle = Objects.requireNonNull(circle, "circle");
        this.angles = Objects.requireNonNull(angles, "angles");
    }

    public Circle circle() { return circle; }
    public AngleRange angles() { return angles; }

    @Override
    public boolean contains(int x, int y) {
        return circle.contains(x, y)
                && angles.containsDirection(x - circle.x(), y - circle.y());
    }

    @Override
    public Bounds bounds() { return circle.bounds(); }
}
