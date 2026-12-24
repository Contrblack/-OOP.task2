package ru.vsu.cs.oop.g1_2.vostrikov.task2.ui;

/** События холста наружу. Холст не знает о слайдерах — слабая связность. */
public interface CanvasListener {
    void centerMoved(int x, int y);
    void radiusWheel(int delta);
    void startAngleWheel(int delta);
    void sweepWheel(int delta);
}