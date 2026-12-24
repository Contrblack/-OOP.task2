package ru.vsu.cs.oop.g1_2.vostrikov.task2.geometry;

// ось Y направлена вниз, поэтому положительный угол идёт по ЧАСОВОЙ стрелке

public final class AngleRange {
    private static final double EPS = 1e-9;

    private final double startDeg;   // нормализован в [0; 360)
    private final double sweepDeg;   // [0; 360]
    private final boolean fullCircle;
    private final boolean reflex;
    private final boolean empty;
    private final double ax, ay, bx, by; // единичные векторы границ OA и OB

    public AngleRange(double startDeg, double sweepDeg) {
        this.fullCircle = sweepDeg >= 360.0;
        double sweep = fullCircle ? 360.0 : sweepDeg % 360.0;
        if (sweep < 0) sweep += 360.0;
        this.startDeg = ((startDeg % 360.0) + 360.0) % 360.0;
        this.sweepDeg = sweep;
        this.empty = !fullCircle && sweep == 0.0;
        this.reflex = !fullCircle && sweep > 180.0;

        double a0 = Math.toRadians(this.startDeg);
        double a1 = a0 + Math.toRadians(sweep);
        this.ax = Math.cos(a0); this.ay = Math.sin(a0);
        this.bx = Math.cos(a1); this.by = Math.sin(a1);
    }

     // Сектор <= 180°: знаки совпадают (И). Сектор > 180°: достаточно одного (ИЛИ)
    public boolean containsDirection(long px, long py) {
        if (empty) return false;
        if (fullCircle) return true;
        double mz = ax * py - ay * px;
        double nz = px * by - py * bx;
        return reflex ? (mz >= -EPS || nz >= -EPS)
                : (mz >= -EPS && nz >= -EPS);
    }

    // Позиция направления в диапазоне: 0 у старта, 1 у конца
    public double fraction(long px, long py) {
        if (empty) return 0.0;
        double angle = Math.toDegrees(Math.atan2(py, px));
        double rel = (angle - startDeg + 360.0) % 360.0;
        return fullCircle ? rel / 360.0 : Math.min(1.0, rel / sweepDeg);
    }

    public double startDeg() { return startDeg; }
    public double sweepDeg() { return sweepDeg; }
    public boolean isFullCircle() { return fullCircle; }
    public boolean isReflex() { return reflex; }
    public boolean isEmpty() { return empty; }
}