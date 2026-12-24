package ru.vsu.cs.oop.g1_2.vostrikov.task2.geometry;

//Инкапсулирует границы и обрезку
public final class Bounds {
    private final int xMin, yMin, xMax, yMax;

    public Bounds(int xMin, int yMin, int xMax, int yMax) {
        this.xMin = xMin;
        this.yMin = yMin;
        this.xMax = xMax;
        this.yMax = yMax;
    }

    // Пересечение с областью холста
    public Bounds clip(int width, int height) {
        return new Bounds(Math.max(0, xMin), Math.max(0, yMin),
                Math.min(width - 1, xMax), Math.min(height - 1, yMax));
    }

    public boolean isEmpty() { return xMin > xMax || yMin > yMax; }

    public int xMin() { return xMin; }
    public int yMin() { return yMin; }
    public int xMax() { return xMax; }
    public int yMax() { return yMax; }
}
