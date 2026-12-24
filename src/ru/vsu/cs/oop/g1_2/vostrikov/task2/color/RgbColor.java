package ru.vsu.cs.oop.g1_2.vostrikov.task2.color;

public final class RgbColor {
    private final int r, g, b;

    public RgbColor(int rgb) {
        this((rgb >> 16) & 0xFF, (rgb >> 8) & 0xFF, rgb & 0xFF);
    }

    public RgbColor(int r, int g, int b) {
        this.r = clamp(r);
        this.g = clamp(g);
        this.b = clamp(b);
    }

    private static int clamp(int v) { return Math.max(0, Math.min(255, v)); }

    public int red() { return r; }
    public int green() { return g; }
    public int blue() { return b; }
    public int toRgb() { return (r << 16) | (g << 8) | b; }

    public RgbColor lerp(RgbColor other, double t) {
        return new RgbColor(lerpRgb(this.toRgb(), other.toRgb(), t));
    }

    public static int lerpRgb(int c0, int c1, double t) {
        double k = Math.max(0.0, Math.min(1.0, t));
        int r = channel(c0, 16) + (int) Math.round((channel(c1, 16) - channel(c0, 16)) * k);
        int g = channel(c0, 8)  + (int) Math.round((channel(c1, 8)  - channel(c0, 8))  * k);
        int b = channel(c0, 0)  + (int) Math.round((channel(c1, 0)  - channel(c0, 0))  * k);
        return (r << 16) | (g << 8) | b;
    }

    private static int channel(int color, int shift) { return (color >> shift) & 0xFF; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof RgbColor)) return false;
        RgbColor c = (RgbColor) o;
        return r == c.r && g == c.g && b == c.b;
    }

    @Override public int hashCode() { return toRgb(); }
    @Override public String toString() { return String.format("#%06X", toRgb()); }
}