package ru.vsu.cs.oop.g1_2.vostrikov.task2.color;

import java.util.Objects;

public final class SolidColor implements ColorInterpolator {
    private final int rgb;

    public SolidColor(RgbColor color) {
        this.rgb = Objects.requireNonNull(color, "color").toRgb();
    }

    @Override
    public int colorAt(int x, int y) { return rgb; }
}