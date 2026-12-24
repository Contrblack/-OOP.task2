package ru.vsu.cs.oop.g1_2.vostrikov.task2.geometry;


public final class Circle {
    private final int xc, yc, r;
    private final long r2;

    public Circle(int xc, int yc, int r) {
        if (r < 0) {
            throw new IllegalArgumentException("Радиус не может быть отрицательным: " + r);
        }
        this.xc = xc;
        this.yc = yc;
        this.r = r;
        this.r2 = (long) r * r;
    }

    public int x() { return xc; }
    public int y() { return yc; }
    public int radius() { return r; }

    public boolean contains(int x, int y) {
        long dx = x - xc, dy = y - yc;
        return dx * dx + dy * dy <= r2;
    }

    // Половина хорды на строке y; -1, если строка не пересекает круг
    public int halfChord(int y) {
        long dy = y - yc;
        long rest = r2 - dy * dy;
        return rest < 0 ? -1 : (int) Math.sqrt(rest);
    }

    public double distanceTo(int x, int y) {
        double dx = x - xc, dy = y - yc;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public Bounds bounds() {
        return new Bounds(xc - r, yc - r, xc + r, yc + r);
    }
}