package ru.vsu.cs.oop.g1_2.vostrikov.task2.color;

@FunctionalInterface
public interface ColorInterpolator {
    int colorAt(int x, int y);
}